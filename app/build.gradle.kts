plugins { id("org.example.gradle.component.application") }

dependencies {
    implementation(projects.bespin)
    implementation(projects.corellia)
    implementation(projects.coruscant)
    implementation(projects.kamino)
    implementation(projects.kashyyyk)
    implementation(projects.naboo)
    implementation(projects.tatooine)
    implementation(libs.slf4j.api)
    implementation(libs.spring.boot)
    implementation(libs.spring.boot.autoconfigure)
    implementation(libs.spring.context)
    implementation(libs.spring.web)
    runtimeOnly(libs.slf4j.simple)

    mockApiApi(libs.guava)
    mockApiApi(libs.kotlin.stdlib)

    testImplementation(libs.junit.jupiter.api)

    testEndToEndApi(libs.junit.jupiter.api)
    testEndToEndImplementation(projects.app) { capabilities { requireFeature("mock-api") } }
    testEndToEndImplementation(libs.guava)
}
