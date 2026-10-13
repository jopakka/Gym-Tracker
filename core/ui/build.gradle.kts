plugins {
    alias(libs.plugins.gymtracker.android.library)
    alias(libs.plugins.gymtracker.android.library.compose)
}

dependencies {
    implementation(projects.assets)
    api(projects.core.designsystem)
}