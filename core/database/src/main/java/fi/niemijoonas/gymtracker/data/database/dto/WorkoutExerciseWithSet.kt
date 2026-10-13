package fi.niemijoonas.gymtracker.data.database.dto

import androidx.room.Embedded
import androidx.room.Relation
import fi.niemijoonas.gymtracker.data.database.model.ExerciseEntity
import fi.niemijoonas.gymtracker.data.database.model.SetEntity
import fi.niemijoonas.gymtracker.data.database.model.WorkoutExerciseEntity

data class WorkoutExerciseWithSet(
    @Embedded val workoutExerciseEntity: WorkoutExerciseEntity,
    @Relation(
        parentColumn = "workoutExerciseId",
        entityColumn = "workoutExerciseId",
        entity = SetEntity::class,
    )
    val sets: List<SetEntity>,

    @Relation(
        parentColumn = "exerciseId",
        entityColumn = "exerciseId",
        entity = ExerciseEntity::class
    )
    val exercise: ExerciseEntity,
)
