package fi.niemijoonas.gymtracker.core.model

data class ExerciseWithSets(
    val exercise: Exercise,
    val sets: List<ExerciseSet>,
)
