plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.jetbrains.kotlin.jvm) apply false
    alias(libs.plugins.jetbrains.kotlin.serialization) apply false
    alias(libs.plugins.compose.compiler) apply false
    alias(libs.plugins.ksp) apply false
    alias(libs.plugins.detekt)
}

tasks.register<dev.detekt.gradle.Detekt>("detektAll") {
    description = "Runs detekt on all modules and generates a single unified report."
    parallel.set(true)
    buildUponDefaultConfig.set(true)
    ignoreFailures.set(true)
    setSource(files(rootDir))
    config.setFrom(files("$rootDir/detekt.yml"))
    include("**/*.kt", "**/*.kts")
    exclude("**/build/**", "**/resources/**")
    reports {
        html.required.set(true)
        html.outputLocation.set(layout.buildDirectory.file("reports/detekt/detekt-all.html"))
        sarif.required.set(true)
        sarif.outputLocation.set(layout.buildDirectory.file("reports/detekt/detekt-all.sarif"))
    }
}

dependencies {
    add("detektPlugins", libs.detekt.compose.rules)
}
