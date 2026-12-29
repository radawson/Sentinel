plugins {
    java
    id("com.gradleup.shadow") version "9.6.1"
}

group = "org.mcmonkey"
version = "2.10.0-SNAPSHOT"
description = "Combat NPCs for Paper"

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(25))
    }
}

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/")
    maven("https://maven.citizensnpcs.co/repo")
    maven("https://maven.freneticllc.com/")
}

dependencies {
    compileOnly("io.papermc.paper:paper-api:26.3.build.278-stable")
    compileOnly("net.citizensnpcs:citizens-main:2.0.45-SNAPSHOT") {
        isTransitive = false
    }
    compileOnly("net.citizensnpcs:citizensapi:2.0.45-SNAPSHOT") {
        isTransitive = false
    }
    implementation("com.freneticllc.freneticutilities:freneticdatasyntax:1.1")
    implementation("org.json:json:20250517")

    compileOnly(files(
        "lib/Vault.jar",
        "lib/war.jar",
        "lib/towny.jar",
        "lib/Factions.jar",
        "lib/MassiveCore.jar",
        "lib/CrackShot.jar",
        "lib/SimpleClans.jar",
        "lib/SimplePets.jar",
        "lib/WorldEdit.jar",
        "lib/WorldGuard.jar"
    ))

    testImplementation("io.papermc.paper:paper-api:26.3.build.278-stable")
    testImplementation("org.junit.jupiter:junit-jupiter:5.13.4")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
    options.release.set(25)
}

tasks.processResources {
    val props = mapOf("version" to project.version)
    inputs.properties(props)
    filesMatching("plugin.yml") {
        expand(props)
    }
}

tasks.jar {
    archiveBaseName.set("Sentinel")
    archiveClassifier.set("plain")
}

tasks.shadowJar {
    archiveBaseName.set("Sentinel")
    archiveClassifier.set("")
    archiveVersion.set(project.version.toString())
    relocate("com.freneticllc", "org.mcmonkey.sentinel.shaded.com.freneticllc")
    relocate("org.json", "org.mcmonkey.sentinel.shaded.org.json")
    dependencies {
        exclude(dependency("io.papermc.paper:paper-api"))
        exclude(dependency("net.citizensnpcs:citizens-main"))
    }
}

tasks.build {
    dependsOn(tasks.shadowJar)
}

tasks.test {
    useJUnitPlatform()
}

tasks.assemble {
    dependsOn(tasks.shadowJar)
}
