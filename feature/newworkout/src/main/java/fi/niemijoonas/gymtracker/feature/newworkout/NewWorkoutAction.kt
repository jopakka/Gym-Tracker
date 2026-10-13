package fi.niemijoonas.gymtracker.feature.newworkout

import fi.niemijoonas.gymtracker.core.model.Exercise

sealed interface NewWorkoutAction {
    data class SelectExercise(val exercise: Exercise) : NewWorkoutAction
    data object AddSelectedExercise : NewWorkoutAction
    data class CreateAndAddExercise(val name: String) : NewWorkoutAction
    data object RetryLoad : NewWorkoutAction
}
