import fi.joonasniemi.gymtracker.buildlogic.convention.library
import fi.joonasniemi.gymtracker.buildlogic.convention.plugin
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies

class KotlinxSerializationConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            with(pluginManager) {
                apply(plugin("kotlin-serialization").get().pluginId)
            }

            dependencies {
                add("implementation", library("kotlinx-serialization-json"))
            }
        }
    }
}