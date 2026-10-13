package fi.niemijoonas.gymtracker.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import fi.niemijoonas.gymtracker.data.database.converters.DurationConverter
import fi.niemijoonas.gymtracker.data.database.converters.InstantConverter
import fi.niemijoonas.gymtracker.data.database.dao.ExerciseDao
import fi.niemijoonas.gymtracker.data.database.dao.WorkoutDao
import fi.niemijoonas.gymtracker.data.database.model.ExerciseEntity
import fi.niemijoonas.gymtracker.data.database.model.SetEntity
import fi.niemijoonas.gymtracker.data.database.model.WorkoutEntity
import fi.niemijoonas.gymtracker.data.database.model.WorkoutExerciseEntity

@Database(
    version = 1,
    entities = [
        ExerciseEntity::class,
        WorkoutEntity::class,
        WorkoutExerciseEntity::class,
        SetEntity::class
    ],
)
@TypeConverters(
    InstantConverter::class,
    DurationConverter::class,
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun workoutDao(): WorkoutDao
    abstract fun exerciseDao(): ExerciseDao
}