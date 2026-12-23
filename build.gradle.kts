plugins {
    kotlin("jvm") version "2.0.21"
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation("junit:junit:4.13.2")
}

sourceSets {
    test {
        kotlin.srcDirs(
            "lab_01_geoquiz/src/main/kotlin",
            "lab_07_testing_custom_view/src/test/kotlin"
        )
    }
}
            "lab_01_geoquiz/src/test/kotlin",
