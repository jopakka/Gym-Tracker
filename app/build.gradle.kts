plugins {
    alias(libs.plugins.gymtracker.android.application)
    alias(libs.plugins.gymtracker.android.application.compose)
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
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)

    implementation(projects.core.ui)
    implementation(projects.core.model)
}