package di

import androidx.room.Room
import fi.niemijoonas.gymtracker.data.database.AppDatabase
import fi.niemijoonas.gymtracker.data.database.dao.ExerciseDao
import fi.niemijoonas.gymtracker.data.database.dao.WorkoutDao
import org.koin.dsl.module

val databaseModule = module {
    single<AppDatabase> {
        Room.databaseBuilder(
            get(),
            AppDatabase::class.java,
            "gym_tracker_database"
        ).build()
    }

    single<WorkoutDao> { get<AppDatabase>().workoutDao() }
    single<ExerciseDao> { get<AppDatabase>().exerciseDao()  }
}