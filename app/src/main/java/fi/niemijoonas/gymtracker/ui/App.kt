package fi.niemijoonas.gymtracker.ui

import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import fi.niemijoonas.gymtracker.core.designsystem.components.GtBackground
import fi.niemijoonas.gymtracker.core.designsystem.theme.GymTrackerTheme
import fi.niemijoonas.gymtracker.core.designsystem.theme.LocalBackgroundTheme
import fi.niemijoonas.gymtracker.feature.home.navigation.Home
import fi.niemijoonas.gymtracker.feature.home.navigation.featureHomeEntryBuilder
import fi.niemijoonas.gymtracker.feature.newexercise.navigation.NewExercise
import fi.niemijoonas.gymtracker.feature.newexercise.navigation.featureNewExerciseEntryBuilder
import fi.niemijoonas.gymtracker.feature.newworkout.NewWorkoutViewModel
import fi.niemijoonas.gymtracker.feature.newworkout.navigation.NewWorkout
import fi.niemijoonas.gymtracker.feature.newworkout.navigation.featureNewWorkoutEntryBuilder

@Composable
fun App() {
    val backStack = rememberNavBackStack(Home)

    GymTrackerTheme {
        GtBackground {
            Scaffold(
                containerColor = Color.Transparent,
                contentColor = contentColorFor(LocalBackgroundTheme.current.color),
            ) { paddingValues ->
                NavDisplay(
                    modifier = Modifier
                        .padding(paddingValues)
                        .consumeWindowInsets(paddingValues),
                    backStack = backStack,
                    entryProvider = entryProvider {
                        featureHomeEntryBuilder(
                            onNavigateToNewWorkout = { backStack.add(NewWorkout) },
                        )
                        featureNewExerciseEntryBuilder(
                            onNavigateBack = { backStack.removeLastOrNull() },
                        )
                        featureNewWorkoutEntryBuilder(
                            onNavigateBack = { backStack.removeLastOrNull() },
                        )
                    },
                )
            }
        }
    }
}
