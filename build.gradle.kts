plugins {
    kotlin("jvm") version "1.9.24"
    application
}

group = "com.alpha"

repositories {
    mavenCentral()
}

application {
    mainClass.set("com.alpha.app.MainKt")
}

kotlin {
    jvmToolchain(17)
}

dependencies {
    testImplementation("org.junit.jupiter:junit-jupiter:5.10.2")
    // Not managed by the jupiter artifact; resolution fails without an explicit version.
    testRuntimeOnly("org.junit.platform:junit-platform-launcher:1.10.2")
}

tasks.test {
    useJUnitPlatform()
    testLogging {
        events("passed", "failed", "skipped")
    }
}
