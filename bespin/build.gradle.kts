plugins { id("org.example.gradle.component.library") }

dependencies {
    api(projects.corellia)
    api(libs.kotlin.stdlib)
    implementation(projects.coruscant)
    implementation(libs.spring.context)

    testImplementation(testFixtures(projects.corellia))
    testImplementation(libs.junit.jupiter.api)
}
