package fi.niemijoonas.gymtracker.feature.newworkout

import fi.niemijoonas.gymtracker.core.model.Exercise

data class NewWorkoutState(
    val exercises: List<Exercise> = emptyList(),
    val selectedExercise: Exercise? = null,
    val isLoading: Boolean = true,
    val isSaving: Boolean = false,
    val error: NewWorkoutError? = null,
)

enum class NewWorkoutError { LOAD, SAVE, DUPLICATE_NAME }
