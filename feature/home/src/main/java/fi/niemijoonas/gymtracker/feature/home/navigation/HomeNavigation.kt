package fi.niemijoonas.gymtracker.feature.home.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import fi.niemijoonas.gymtracker.feature.home.HomeScreen
import kotlinx.serialization.Serializable

@Serializable
data object Home : NavKey

fun EntryProviderScope<NavKey>.featureHomeEntryBuilder(
    onNavigateToNewWorkout: () -> Unit,
) {
    entry<Home> {
        HomeScreen(
            onNavigateToNewWorkout = onNavigateToNewWorkout,
        )
    }
}