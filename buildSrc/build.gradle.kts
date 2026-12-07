repositories {
	mavenCentral()
	maven { url = uri("https://jitpack.io") }
	exclusiveContent {
		forRepository { maven { url = uri(rootDir.parentFile.resolve("build/core-maven")) } }
		filter { includeModule("org.mtr", "transport-simulation-core-build-tools") }
	}
}

dependencies {
	implementation("com.google.code.gson:gson:2.15.0")
	implementation("com.github.crowdin:crowdin-api-client-java:1.38.1")
	implementation("it.unimi.dsi:fastutil:8.5.19")
	implementation("commons-io:commons-io:2.22.0")
	implementation("org.apache.httpcomponents:httpmime:4.5.14")
	implementation("org.mtr:transport-simulation-core-build-tools:1.0.2")
	runtimeOnly("log4j:log4j:1.2.17")
	runtimeOnly("org.jspecify:jspecify:1.0.1")
}
