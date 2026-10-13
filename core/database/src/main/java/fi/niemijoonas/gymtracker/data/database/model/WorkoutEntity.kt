package fi.niemijoonas.gymtracker.data.database.model

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import kotlin.time.Duration
import kotlin.time.Instant
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@Entity(
    tableName = "workouts",
)
@OptIn(ExperimentalUuidApi::class)
data class WorkoutEntity(
    val date: Instant,
    val duration: Duration,
    @PrimaryKey val workoutId: String = Uuid.generateV7().toString(),
)
