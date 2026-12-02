plugins {
    kotlin("jvm") version "2.4.21"
    kotlin("plugin.serialization") version "2.4.21"
    id("com.gradleup.shadow") version "9.6.1"
}

group = "com.github.MH321Productions"
version = "0.0.1"

repositories {
    mavenCentral()
    maven(url = "https://repo.papermc.io/repository/maven-public/") {
        name = "papermc"
    }
    mavenLocal()
}

dependencies {
    testImplementation(kotlin("test"))
    testImplementation("org.junit.jupiter:junit-jupiter-params:6.1.2")
    testImplementation(libs.paper.api)

    compileOnly(libs.paper.api)
    compileOnly(libs.serverApi)

    implementation(libs.kotlinx.serialization)
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(25))
}

kotlin {
    jvmToolchain(25)
}

tasks {
    test {
        useJUnitPlatform()
    }

    processResources {
        filesMatching(listOf("*.yml")) {
            expand(
                "version" to project.version
            )
        }
    }

    shadowJar {
        duplicatesStrategy = DuplicatesStrategy.INCLUDE
    }

    register<Copy>("copyToServer") {
        dependsOn(shadowJar)
        description = "Copies plugin file to specified server"
        from("build/libs")
        into(project.gradle.startParameter.projectProperties["serverDir"] ?: throw GradleException("serverDir property is missing"))
        include("${project.name}-${project.version}-all.jar")
    }
}