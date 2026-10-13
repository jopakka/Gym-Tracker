package fi.niemijoonas.gymtracker.data.database.dto

import androidx.room.Embedded
import androidx.room.Relation
import fi.niemijoonas.gymtracker.data.database.model.WorkoutEntity
import fi.niemijoonas.gymtracker.data.database.model.WorkoutExerciseEntity

data class WorkoutWithExercises(
    @Embedded val workoutEntity: WorkoutEntity,
    @Relation(
        parentColumn = "workoutId",
        entityColumn = "workoutId",
        entity = WorkoutExerciseEntity::class
    )
    val exercises: List<WorkoutExerciseEntity>,
)
