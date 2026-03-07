import com.android.build.api.dsl.ApplicationExtension
import fi.joonasniemi.gymtracker.buildlogic.convention.configureAndroidCompose
import fi.joonasniemi.gymtracker.buildlogic.convention.plugin
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.apply
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.getByType
import kotlin.text.get

class AndroidApplicationComposeConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            val extension = extensions.getByType<ApplicationExtension>()
            configureAndroidCompose(extension)
        }
    }
}