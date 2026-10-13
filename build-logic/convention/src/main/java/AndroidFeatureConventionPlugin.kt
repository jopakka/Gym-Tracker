import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.dsl.LibraryExtension
import fi.joonasniemi.gymtracker.buildlogic.convention.configureKotlinAndroid
import fi.joonasniemi.gymtracker.buildlogic.convention.library
import fi.joonasniemi.gymtracker.buildlogic.convention.libs
import fi.joonasniemi.gymtracker.buildlogic.convention.plugin
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.apply
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.getByType

class AndroidFeatureConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply {
                apply(plugin("gymtracker-android-library").get().pluginId)
                apply(plugin("gymtracker-android-library-compose").get().pluginId)
                apply(plugin("gymtracker-android-koin").get().pluginId)
                apply(plugin("gymtracker-kotlin-serialization").get().pluginId)
            }

            dependencies {
                add("implementation", library("androidx-navigation3-runtime"))
                add("implementation", project(":core:ui"))
            }
        }
    }
}