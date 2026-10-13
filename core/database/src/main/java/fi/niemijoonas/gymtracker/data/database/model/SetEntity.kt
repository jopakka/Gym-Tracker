package fi.niemijoonas.gymtracker.data.database.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@Entity(
    tableName = "sets",
    foreignKeys = [
        ForeignKey(
            entity = WorkoutExerciseEntity::class,
            parentColumns = ["workoutExerciseId"],
            childColumns = ["workoutExerciseId"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
    indices = [Index("workoutExerciseId")],
)
@OptIn(ExperimentalUuidApi::class)
data class SetEntity(
    val workoutExerciseId: String,
    val reps: Int,
    val weightKg: Float,
    @PrimaryKey val setId: String = Uuid.generateV7().toString(),
)
