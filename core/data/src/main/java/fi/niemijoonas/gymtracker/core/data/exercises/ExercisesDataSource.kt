package fi.niemijoonas.gymtracker.core.data.exercises

import fi.niemijoonas.gymtracker.core.model.Exercise
import kotlinx.coroutines.flow.Flow

interface ExercisesDataSource {
    fun observeExercises(): Flow<List<Exercise>>
    suspend fun createExercise(
        name: String,
    ): Exercise
}
