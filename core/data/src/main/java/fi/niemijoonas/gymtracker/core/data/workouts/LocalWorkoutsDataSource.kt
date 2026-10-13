package fi.niemijoonas.gymtracker.core.data.workouts

import fi.niemijoonas.gymtracker.core.model.Exercise
import fi.niemijoonas.gymtracker.core.model.ExerciseWithSets
import fi.niemijoonas.gymtracker.data.database.dao.ExerciseDao
import fi.niemijoonas.gymtracker.data.database.dao.WorkoutDao
import fi.niemijoonas.gymtracker.data.database.model.ExerciseEntity
import fi.niemijoonas.gymtracker.data.database.model.SetEntity
import fi.niemijoonas.gymtracker.data.database.model.WorkoutEntity
import fi.niemijoonas.gymtracker.data.database.model.WorkoutExerciseEntity
import kotlin.time.Duration
import kotlin.time.Instant
import kotlinx.coroutines.flow.map

class LocalWorkoutsDataSource(
    private val workoutDao: WorkoutDao,
) : WorkoutsDataSource {
    override fun observeExercisesForDay(start: Instant, end: Instant) =
        workoutDao.observeExercisesForDay(start, end).map { exercises ->
            exercises.map { Exercise(name = it.name, id = it.exerciseId) }
        }

    override suspend fun addExerciseForDay(start: Instant, end: Instant, now: Instant, exerciseId: String) {
        workoutDao.addExerciseForDay(start, end, now, exerciseId)
    }

    override suspend fun createWorkout(
        date: Instant,
        duration: Duration,
        exercises: List<ExerciseWithSets>,
    ) {
        val workout = WorkoutEntity(date = date, duration = duration)
        workoutDao.insert(workout)

        exercises.forEach {
            val workoutExercise = WorkoutExerciseEntity(
                workoutId = workout.workoutId,
                exerciseId = it.exercise.id,
            )
            workoutDao.insertWorkoutExercise(workoutExercise)

            val sets = it.sets.map { set ->
                SetEntity(
                    workoutExerciseId = workoutExercise.workoutExerciseId,
                    reps = set.reps,
                    weightKg = set.weightKg,
                )
            }
            workoutDao.insertSets(*sets.toTypedArray())
        }
    }
}
