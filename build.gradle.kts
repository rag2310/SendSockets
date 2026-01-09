plugins {
    kotlin("jvm") version "2.2.20"
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    implementation("com.corundumstudio.socketio:netty-socketio:2.0.13")
    implementation("org.slf4j:slf4j-simple:2.0.17") // Para ver logs y errores
}

tasks.test {
    useJUnitPlatform()
}