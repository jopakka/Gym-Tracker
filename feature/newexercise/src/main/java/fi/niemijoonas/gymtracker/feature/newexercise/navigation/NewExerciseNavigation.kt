package fi.niemijoonas.gymtracker.feature.newexercise.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import fi.niemijoonas.gymtracker.feature.newexercise.NewExerciseScreen
import kotlinx.serialization.Serializable

@Serializable
data object NewExercise : NavKey

fun EntryProviderScope<NavKey>.featureNewExerciseEntryBuilder(
    onNavigateBack: () -> Unit,
) {
    entry<NewExercise> {
        NewExerciseScreen(
            onNavigateBack = onNavigateBack,
        )
    }
}