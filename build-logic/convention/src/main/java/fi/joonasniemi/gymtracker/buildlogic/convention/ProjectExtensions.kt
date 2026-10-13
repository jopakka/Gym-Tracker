package fi.joonasniemi.gymtracker.buildlogic.convention

import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalog
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.api.internal.catalog.RootProjectAccessorSourceGenerator
import org.gradle.kotlin.dsl.getByType

val Project.libs
    get(): VersionCatalog = extensions.getByType<VersionCatalogsExtension>().named("libs")

/**
 * Shorthand for libs.findVersion([alias]).get().toString()
 */
fun Project.version(alias: String): String = libs.findVersion(alias).get().toString()

/**
 * Shorthand for libs.findPlugin([alias]).get()
 */
fun Project.plugin(alias: String) = libs.findPlugin(alias).get()

/**
 * Shorthand for libs.findLibrary([alias]).get()
 */
fun Project.library(alias: String) = libs.findLibrary(alias).get()
