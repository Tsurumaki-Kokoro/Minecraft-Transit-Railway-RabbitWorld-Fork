# Requires PowerShell 7, a Java 25 Gradle runtime, Java 21 and Node 24.
[CmdletBinding()]
param([switch]$Offline, [switch]$RefreshCore)

$ErrorActionPreference = 'Stop'
$root = Split-Path -Parent $PSScriptRoot
$revision = 'a10f31dc01545b916197454de48c618e0cfe5567'
$coreVersion = '1.0.2'
$core = Join-Path $root "build/core-source/$revision"
$maven = Join-Path $root 'build/core-maven/org/mtr'
$wrapper = Join-Path $root ($IsWindows ? 'gradlew.bat' : 'gradlew')
$npm = $IsWindows ? 'npm.cmd' : 'npm'
$gradleOptions = @('--no-daemon', '-Porg.gradle.java.installations.fromEnv=JAVA21_HOME')
if ($Offline) { $gradleOptions += '--offline' }

function Invoke-Checked {
    param([string]$Program, [string[]]$Arguments)
    & $Program @Arguments
    if ($LASTEXITCODE -ne 0) { throw "$Program exited with code $LASTEXITCODE." }
}

function Install-CoreJar {
    param([string]$Artifact, [string]$Jar)
    $directory = Join-Path $maven "$Artifact/$coreVersion"
    $base = "$Artifact-$coreVersion"
    New-Item -ItemType Directory -Force $directory | Out-Null
    Set-Content -Encoding utf8NoBOM (Join-Path $directory "$base.pom") @"
<project xmlns="http://maven.apache.org/POM/4.0.0">
  <modelVersion>4.0.0</modelVersion>
  <groupId>org.mtr</groupId>
  <artifactId>$Artifact</artifactId>
  <version>$coreVersion</version>
</project>
"@
    $staged = Join-Path $directory "$base.jar.tmp"
    Copy-Item -LiteralPath $Jar -Destination $staged
    Move-Item -LiteralPath $staged -Destination (Join-Path $directory "$base.jar") -Force
}

Push-Location $root
try {
    $coreArtifact = 'transport-simulation-core'
    $toolsArtifact = 'transport-simulation-core-build-tools'
    $artifacts = @($coreArtifact, $toolsArtifact)
    $missing = $artifacts | Where-Object {
        !(Test-Path -LiteralPath (Join-Path $maven "$_/$coreVersion/$_-$coreVersion.jar")) -or
        !(Test-Path -LiteralPath (Join-Path $maven "$_/$coreVersion/$_-$coreVersion.pom"))
    }
    if ($missing -or $RefreshCore) {
        if ($Offline) { throw 'Run this script without -Offline once to prepare the core Maven repository.' }
        if (!(Test-Path -LiteralPath (Join-Path $core '.git'))) {
            New-Item -ItemType Directory -Force $core | Out-Null
            Invoke-Checked git @('-C', $core, 'init', '--quiet')
        }
        Invoke-Checked git @('-C', $core, 'fetch', '--depth=1',
            'https://github.com/Minecraft-Transit-Railway/Transport-Simulation-Core.git', $revision)
        Invoke-Checked git @('-C', $core, 'checkout', '--quiet', '--detach', $revision)
        $coreOptions = $gradleOptions + @('-I', (Join-Path $PSScriptRoot 'core-bootstrap.init.gradle'))
        Invoke-Checked $wrapper ($coreOptions + @('-p', $core, 'generateVersion', 'generateSchemaClasses'))
        $coreWebsite = Join-Path $core 'website'
        Invoke-Checked $npm @('ci', '--force', '--prefix', $coreWebsite)
        Invoke-Checked $npm @('run', 'build', '--prefix', $coreWebsite)
        Invoke-Checked $wrapper ($coreOptions + @('-p', $core, 'shadowJar'))
        Install-CoreJar $coreArtifact (Join-Path $core "build/libs/Transport-Simulation-Core-$coreVersion.jar")
        Install-CoreJar $toolsArtifact (Join-Path $core "buildSrc/build/libs/Transport-Simulation-Core-Build-Tools-$coreVersion.jar")
    }

    $neoOptions = $gradleOptions + @('--configure-on-demand')
    if (!$Offline) {
        Invoke-Checked $wrapper ($neoOptions + @(':1.21.1-neoforge:setupWebsiteFiles'))
        Invoke-Checked $npm @('ci', '--prefix', 'website')
        Invoke-Checked $npm @('run', 'build', '--prefix', 'website')
    }
    if (!(Test-Path -LiteralPath 'website/dist/website/browser/index.html')) {
        throw 'The resource-pack editor website is missing. Run the script without -Offline to generate it.'
    }
    Invoke-Checked $wrapper ($neoOptions + @(':1.21.1-neoforge:setupFiles'))
    Invoke-Checked $wrapper ($neoOptions + @(':1.21.1-neoforge:buildAndCollect'))
} finally {
    Pop-Location
}
