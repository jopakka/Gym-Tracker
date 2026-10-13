import fi.joonasniemi.gymtracker.buildlogic.convention.library
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies

class AndroidKoinConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            dependencies {
                val bom = library("koin-bom")
                add("implementation", project.dependencies.platform(bom))
                add("implementation", library("koin-android"))
                add("implementation", library("koin-androidx-compose"))
            }
        }
    }
}