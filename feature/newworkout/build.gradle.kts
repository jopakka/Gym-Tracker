plugins {
    alias(libs.plugins.gymtracker.android.feature)
}

dependencies {
    implementation(projects.assets)
    implementation(projects.core.data)
    implementation(projects.core.model)
    implementation(libs.timber)
}