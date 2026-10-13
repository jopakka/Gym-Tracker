plugins {
    alias(libs.plugins.gymtracker.android.library)
    alias(libs.plugins.gymtracker.android.koin)
}

dependencies {
    testImplementation(libs.junit)
    implementation(projects.core.database)
    implementation(projects.core.model)
}
