plugins {
    id("org.example.gradle.base.dependency-rules")
    id("org.example.gradle.base.lifecycle")
    id("org.example.gradle.feature.use-all-catalog-versions")
    id("org.example.gradle.check.format-gradle")
}

javaPlatform.allowDependencies()

dependencies { api(platform(libs.spring.boot.dependencies)) }
