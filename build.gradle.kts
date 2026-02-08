plugins {
    kotlin("jvm") version "2.3.10"
    id("tech.mappie.plugin") version "2.3.10-2.3.1"
}

group = "com.thomaslhostis.mappiecompileissue"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.jetbrains.kotlinx:kotlinx-datetime:0.7.1")
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}
