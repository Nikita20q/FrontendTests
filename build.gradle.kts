plugins {
    id("java")
    id("io.qameta.allure") version "2.12.0"
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.seleniumhq.selenium:selenium-java:4.15.0")

    implementation("io.github.bonigarcia:webdrivermanager:5.6.2")

    implementation("com.codeborne:selenide:7.3.0")

    testImplementation("io.cucumber:cucumber-java:7.15.0")
    testImplementation("io.cucumber:cucumber-junit-platform-engine:7.15.0")

    testImplementation("org.junit.platform:junit-platform-suite:1.10.0")

    testImplementation("io.qameta.allure:allure-cucumber7-jvm:2.25.0")
    testImplementation("io.qameta.allure:allure-selenide:2.25.0")

    implementation("org.slf4j:slf4j-simple:2.0.9")

    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

allure {
    version.set("2.25.0")
}

tasks.test {
    useJUnitPlatform()
}
