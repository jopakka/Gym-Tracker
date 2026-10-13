package fi.niemijoonas.gymtracker.data.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import fi.niemijoonas.gymtracker.data.database.dto.WorkoutExerciseWithSet
import fi.niemijoonas.gymtracker.data.database.dto.WorkoutWithExercises
import fi.niemijoonas.gymtracker.data.database.model.ExerciseEntity
import fi.niemijoonas.gymtracker.data.database.model.SetEntity
import fi.niemijoonas.gymtracker.data.database.model.WorkoutEntity
import fi.niemijoonas.gymtracker.data.database.model.WorkoutExerciseEntity
import kotlinx.coroutines.flow.Flow
import kotlin.time.Instant

@Dao
interface WorkoutDao {
    @Query("SELECT * FROM workouts WHERE date >= :start AND date < :end ORDER BY date LIMIT 1")
    suspend fun findForDay(start: Instant, end: Instant): WorkoutEntity?

    @Query("SELECT EXISTS(SELECT 1 FROM workout_exercises WHERE workoutId = :workoutId AND exerciseId = :exerciseId)")
    suspend fun containsExercise(workoutId: String, exerciseId: String): Boolean

    @Transaction
    suspend fun addExerciseForDay(start: Instant, end: Instant, now: Instant, exerciseId: String) {
        val workout = findForDay(start, end) ?: WorkoutEntity(
            date = now,
            duration = kotlin.time.Duration.ZERO,
        ).also { insert(it) }
        if (!containsExercise(workout.workoutId, exerciseId)) {
            insertWorkoutExercise(WorkoutExerciseEntity(workoutId = workout.workoutId, exerciseId = exerciseId))
        }
    }

    @Query("""
        SELECT DISTINCT exercises.* FROM exercises
        INNER JOIN workout_exercises ON exercises.exerciseId = workout_exercises.exerciseId
        INNER JOIN workouts ON workouts.workoutId = workout_exercises.workoutId
        WHERE workouts.date >= :start AND workouts.date < :end
        ORDER BY exercises.name
    """)
    fun observeExercisesForDay(start: Instant, end: Instant): Flow<List<ExerciseEntity>>

    @Insert
    suspend fun insert(workout: WorkoutEntity)

    @Insert
    suspend fun insertWorkoutExercise(exercise: WorkoutExerciseEntity)

    @Insert
    suspend fun insertSets(vararg set: SetEntity)

    @Transaction
    @Query("SELECT * FROM workout_exercises WHERE workoutExerciseId = :id")
    suspend fun getWithDetails(id: String): WorkoutExerciseWithSet?

    @Query("""
        SELECT * FROM workouts
        WHERE date BETWEEN :start AND :end
        ORDER BY date DESC
    """)
    fun getBetweenTime(start: Instant, end: Instant): Flow<List<WorkoutEntity>>
}
