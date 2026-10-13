package fi.niemijoonas.gymtracker.core.model

data class ExerciseSet(
    val reps: Int,
    val weightKg: Float,
    val exerciseId: String = "",
    val setId: String = "",
)
