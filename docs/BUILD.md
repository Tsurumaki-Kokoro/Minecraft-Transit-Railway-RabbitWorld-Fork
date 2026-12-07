# Build NeoForge 1.21.1

Install PowerShell 7, Git, JDK 25, JDK 21, and Node.js 24 with npm. Set JAVA_HOME to JDK 25 and JAVA21_HOME to JDK 21. Paths can contain spaces. The Gradle wrapper runs on JDK 25 and uses JDK 21 to compile the mod.

Run from the repository root:

```powershell
pwsh -File gradle/build-neoforge.ps1
```

The first build fetches Transport Simulation Core 1.0.2 at commit a10f31dc01545b916197454de48c618e0cfe5567, builds its website and shaded JAR, and prepares the matching schema generator. The generator at this revision already exposes generateJava. The two artifacts are stored in build/core-maven. This process uses the public source repository and needs no GitHub Packages token.

The same script generates and builds the resource-pack editor from website/, runs setupFiles, then runs buildAndCollect with tests. Release JARs go to build/release/. Stonecutter still manages the upstream multi-version project structure. This script and CI target 1.21.1-neoforge.

After a successful online build, reuse the provisioned artifacts, frontend assets and Gradle cache with:

```powershell
pwsh -File gradle/build-neoforge.ps1 -Offline
```

The offline option passes --offline to Gradle and skips the Git and npm build steps. Existing setup helpers may still attempt to refresh optional assets. To rebuild the core and schema generator, run the script with -RefreshCore.

For routine Java changes after setup, run the target directly:

```powershell
./gradlew --configure-on-demand -Porg.gradle.java.installations.fromEnv=JAVA21_HOME :1.21.1-neoforge:buildAndCollect
```

On Windows, use gradlew.bat for direct Gradle commands.

## Website development

Generate the TypeScript schema types before starting the editor:

```powershell
./gradlew --configure-on-demand :1.21.1-neoforge:setupWebsiteFiles
npm ci --prefix website
npm run start --prefix website
```

If generated Java classes are missing after checkout, run the build script once. If an IDE reports syntax or API errors in versioned source, check that it is using the NeoForge 1.21.1 Stonecutter variant.

## Related docs

- [Running and packaging](RUNNING.md)
- [Endpoint reference](API.md)
- [Schema generation](SCHEMA.md)
