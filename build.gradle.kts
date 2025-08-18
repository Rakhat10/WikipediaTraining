plugins {
    kotlin("jvm") version "2.0.0"
}

repositories {
    mavenCentral()
    google()
}

dependencies {
    // Appium Java Client — ОБНОВЛЯЕМ
    testImplementation("io.appium:java-client:9.2.3")

    // Selenium — ПИННИМ совместимую версию (ты уже ставил 4.21.0)
    testImplementation(platform("org.seleniumhq.selenium:selenium-bom:4.21.0"))
    testImplementation("org.seleniumhq.selenium:selenium-java")

    // JUnit 5
    testImplementation(platform("org.junit:junit-bom:5.10.2"))
    testImplementation("org.junit.jupiter:junit-jupiter-api")
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine")

    // AssertJ + логгер
    testImplementation("org.assertj:assertj-core:3.26.0")
    testImplementation("org.slf4j:slf4j-simple:2.0.13")
}



tasks.test {
    useJUnitPlatform()
    testLogging {
        events("passed","skipped","failed","standardOut","standardError")
        exceptionFormat = org.gradle.api.tasks.testing.logging.TestExceptionFormat.FULL
        showStackTraces = true
        showStandardStreams = true
    }
}

kotlin { jvmToolchain(17) }
