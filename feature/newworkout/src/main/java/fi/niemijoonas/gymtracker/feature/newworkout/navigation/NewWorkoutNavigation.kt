package fi.niemijoonas.gymtracker.feature.newworkout.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import fi.niemijoonas.gymtracker.feature.newworkout.NewWorkoutScreen
import kotlinx.serialization.Serializable

@Serializable
data object NewWorkout : NavKey

fun EntryProviderScope<NavKey>.featureNewWorkoutEntryBuilder(
    onNavigateBack: () -> Unit,
) {
    entry<NewWorkout> {
        NewWorkoutScreen(
            onNavigateBack = onNavigateBack,
        )
    }
}
