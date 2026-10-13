package fi.niemijoonas.gymtracker.core.data.exercises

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

class LocalExercisesDataSource(
    private val exerciseDao: ExerciseDao,
) : ExercisesDataSource {
    override fun observeExercises() = exerciseDao.observeAll().map { exercises ->
        exercises.map { Exercise(name = it.name, id = it.exerciseId) }
    }

    override suspend fun createExercise(name: String): Exercise {
        val exercise = ExerciseEntity(name = name)
        exerciseDao.insertAll(exercise)
        return Exercise(name = name, id = exercise.exerciseId)
    }
}
