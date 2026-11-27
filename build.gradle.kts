val kotlinxCoroutinesVersion = "1.11.0"
val springBootVersion = "4.2.0"
val kotlinVersion = "2.3.21"

plugins {
    kotlin("jvm") version "2.3.21"
    kotlin("kapt") version "2.3.21"
    kotlin("plugin.spring") version "2.3.21"
    kotlin("plugin.lombok") version "2.3.21"
    id("org.springframework.boot") version "4.1.1"
    id("io.spring.dependency-management") version "1.1.7"
    application
}

group = "xyz.colmmurphy"
version = "0.0.1-SNAPSHOT"

application {
    mainClass.set("xyz.colmmurphy.colmmurphyxyzbackend.ColmmurphyxyzBackendApplicationKt")
}

configurations {
    compileOnly {
        extendsFrom(configurations.annotationProcessor.get())
    }
}

configurations.all {
    resolutionStrategy {
        failOnNonReproducibleResolution()
    }
}

dependencies {
    implementation("com.adamratzman:spotify-api-kotlin-core:4.1.3")
    implementation("com.fasterxml.jackson.module:jackson-module-kotlin:2.22.3")

    implementation("org.jetbrains.kotlin:kotlin-reflect:$kotlinVersion")
    implementation("org.jetbrains.kotlinx:kotlinx-html-jvm:0.12.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:$kotlinxCoroutinesVersion")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-reactor:$kotlinxCoroutinesVersion")
    annotationProcessor("org.projectlombok:lombok:1.18.48")
    compileOnly("org.projectlombok:lombok:1.18.48")

    annotationProcessor("org.springframework.boot:spring-boot-configuration-processor:$springBootVersion")
    kapt("org.springframework.boot:spring-boot-configuration-processor:$springBootVersion")
    developmentOnly("org.springframework.boot:spring-boot-devtools:$springBootVersion")
    implementation("org.springframework.boot:spring-boot-starter-data-rest:$springBootVersion")
    implementation("org.springframework.boot:spring-boot-starter-webclient:$springBootVersion")
    implementation("org.springframework.boot:spring-boot-starter-webmvc:$springBootVersion")
}

kotlin {
    compilerOptions {
        freeCompilerArgs.addAll("-Xjsr305=strict", "-Xannotation-default-target=param-property")
    }
}

tasks {
    processResources {
        duplicatesStrategy = DuplicatesStrategy.WARN
    }
}

kapt {
    keepJavacAnnotationProcessors = true
}
