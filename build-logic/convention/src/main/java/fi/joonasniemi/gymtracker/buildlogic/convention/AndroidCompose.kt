package fi.joonasniemi.gymtracker.buildlogic.convention

import com.android.build.api.dsl.CommonExtension
import org.gradle.api.Project
import org.gradle.api.provider.Provider
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies
import org.jetbrains.kotlin.compose.compiler.gradle.ComposeCompilerGradlePluginExtension

/**
 * Configure Compose-specific options
 */
internal fun Project.configureAndroidCompose(
    commonExtension: CommonExtension,
) = with(commonExtension) {
    pluginManager.apply {
        apply(plugin("kotlin-compose").get().pluginId)
    }

    buildFeatures.apply {
        compose = true
    }
}
