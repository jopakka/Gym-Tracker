package fi.joonasniemi.gymtracker.buildlogic.convention

import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.dsl.CommonExtension
import org.gradle.api.Project
import kotlin.invoke

/**
 * Configure base Kotlin with Android options
 */
internal fun Project.configureKotlinAndroid(
    commonExtension: CommonExtension,
) = with(commonExtension) {
    val moduleName = path.split(":").drop(1).joinToString(".")
    namespace = "fi.joonasniemi.gymtracker.$moduleName"

    compileSdk = version("android-compileSdk").toInt()

    defaultConfig.apply {
        minSdk = version("android-minSdk").toInt()
    }

    packaging.apply {
        resources {
            excludes += listOf("/META-INF/{AL2.0,LGPL2.1}")
        }
    }
}

internal fun Project.configureKotlinAndroidApplication(
    commonExtension: ApplicationExtension,
) = with(commonExtension) {
    defaultConfig.apply {
        targetSdk = version("android-targetSdk").toInt()
    }
}
