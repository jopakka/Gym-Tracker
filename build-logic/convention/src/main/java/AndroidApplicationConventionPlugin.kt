import com.android.build.api.dsl.ApplicationExtension
import fi.joonasniemi.gymtracker.buildlogic.convention.configureKotlinAndroid
import fi.joonasniemi.gymtracker.buildlogic.convention.configureKotlinAndroidApplication
import fi.joonasniemi.gymtracker.buildlogic.convention.plugin
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.getByType

class AndroidApplicationConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply {
                apply(plugin("android-application").get().pluginId)
            }

            val extension = extensions.getByType<ApplicationExtension>()
            configureKotlinAndroid(extension)
            configureKotlinAndroidApplication(extension)
        }
    }
}