plugins {
    kotlin("jvm") version "2.2.0"
    id("tech.mappie.plugin") version "2.2.0-1.4.1"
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