plugins {
    alias(libs.plugins.gymtracker.android.library)
    alias(libs.plugins.gymtracker.android.library.compose)
}

dependencies {
    api(projects.core.designsystem)
}