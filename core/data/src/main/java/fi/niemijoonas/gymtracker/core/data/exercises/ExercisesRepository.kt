package fi.niemijoonas.gymtracker.core.data.exercises

import fi.niemijoonas.gymtracker.core.model.Exercise
import fi.niemijoonas.gymtracker.core.model.ExerciseWithSets
import kotlin.time.Duration
import kotlin.time.Instant

class ExercisesRepository(
    private val dataSource: ExercisesDataSource,
) {
    fun observeExercises() = dataSource.observeExercises()

    suspend fun createExercise(
        name: String,
    ): Exercise {
        return dataSource.createExercise(name = name)
    }
}
