package fi.niemijoonas.gymtracker.core.data.workouts

import fi.niemijoonas.gymtracker.core.model.Exercise
import fi.niemijoonas.gymtracker.core.model.ExerciseWithSets
import kotlin.time.Duration
import kotlin.time.Instant
import kotlinx.coroutines.flow.Flow

interface WorkoutsDataSource {
    fun observeExercisesForDay(start: Instant, end: Instant): Flow<List<Exercise>>
    suspend fun addExerciseForDay(start: Instant, end: Instant, now: Instant, exerciseId: String)

    suspend fun createWorkout(
        date: Instant,
        duration: Duration,
        exercises: List<ExerciseWithSets>,
    )
}
