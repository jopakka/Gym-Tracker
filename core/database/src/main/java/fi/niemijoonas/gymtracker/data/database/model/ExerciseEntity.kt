package fi.niemijoonas.gymtracker.data.database.model

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@Entity(
    tableName = "exercises",
    indices = [Index("name", unique = true)]
)
@OptIn(ExperimentalUuidApi::class)
data class ExerciseEntity(
    val name: String,
    @PrimaryKey val exerciseId: String = Uuid.generateV7().toString(),
)
