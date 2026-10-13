import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    `kotlin-dsl`
}

group = "fi.joonasniemi.gymtracker.buildlogic.convention"

kotlin {
    jvmToolchain(libs.versions.android.jvmTarget.get().toString().toInt())
}

dependencies {
    compileOnly(libs.android.gradlePlugin)
    compileOnly(libs.compose.gradlePlugin)
    compileOnly(libs.kotlin.gradlePlugin)
}

tasks {
    validatePlugins {
        enableStricterValidation = true
        failOnWarning = true
    }
}

gradlePlugin {
    plugins {
        register("androidApplication") {
            id = libs.plugins.gymtracker.android.application.asProvider().get().pluginId
            implementationClass = "AndroidApplicationConventionPlugin"
        }
        register("androidApplicationCompose") {
            id = libs.plugins.gymtracker.android.application.compose.get().pluginId
            implementationClass = "AndroidApplicationComposeConventionPlugin"
        }
        register("androidLibrary") {
            id = libs.plugins.gymtracker.android.library.asProvider().get().pluginId
            implementationClass = "AndroidLibraryConventionPlugin"
        }
        register("androidLibraryCompose") {
            id = libs.plugins.gymtracker.android.library.compose.get().pluginId
            implementationClass = "AndroidLibraryComposeConventionPlugin"
        }
        register("androidKoin") {
            id = libs.plugins.gymtracker.android.koin.get().pluginId
            implementationClass = "AndroidKoinConventionPlugin"
        }
        register("kotlinSerialization") {
            id = libs.plugins.gymtracker.kotlin.serialization.get().pluginId
            implementationClass = "KotlinxSerializationConventionPlugin"
        }
        register("androidFeature") {
            id = libs.plugins.gymtracker.android.feature.get().pluginId
            implementationClass = "AndroidFeatureConventionPlugin"
        }
    }
}