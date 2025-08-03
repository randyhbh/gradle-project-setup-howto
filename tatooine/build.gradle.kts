plugins { id("org.example.gradle.component.library") }

dependencies {
    api(libs.kotlin.stdlib)
    api(libs.spring.boot)
    api(libs.spring.context)
    implementation(libs.zookeeper)

    testImplementation(libs.junit.jupiter.api)
}
