plugins {
    kotlin("jvm") version "2.4.21"
    kotlin("plugin.serialization") version "2.4.21"
    id("io.ktor.plugin") version "3.6.2"
}

group = "com.github.MH321Productions"
version = "0.0.1"

repositories {
    mavenCentral()
    maven(url = "https://repo.papermc.io/repository/maven-public/") {
        name = "papermc"
    }
}

dependencies {
    testImplementation(kotlin("test"))
    testImplementation("org.junit.jupiter:junit-jupiter-params:6.1.2")
    testImplementation(libs.paper.api)

    compileOnly(libs.paper.api)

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
}

ktor {
    fatJar {
        archiveFileName = "PG-Murder.jar"
    }
}