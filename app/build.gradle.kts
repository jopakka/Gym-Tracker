plugins {
    alias(libs.plugins.gymtracker.android.application)
    alias(libs.plugins.gymtracker.android.application.compose)
    alias(libs.plugins.gymtracker.kotlin.serialization)
    alias(libs.plugins.gymtracker.android.koin)
}

android {
    namespace = "fi.niemijoonas.gymtracker"

    defaultConfig {
        applicationId = "fi.niemijoonas.gymtracker"
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    buildFeatures {
        buildConfig = true
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)

    implementation(libs.androidx.navigation3.ui)
    implementation(libs.androidx.navigation3.runtime)

    implementation(libs.timber)

    implementation(projects.core.ui)
    implementation(projects.core.model)
    implementation(projects.core.data)

    implementation(projects.feature.home)
    implementation(projects.feature.newexercise)
    implementation(projects.feature.newworkout)
}