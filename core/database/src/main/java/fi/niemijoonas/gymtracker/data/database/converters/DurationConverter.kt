package fi.niemijoonas.gymtracker.data.database.converters

import androidx.room.TypeConverter
import kotlin.time.Duration
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Instant

class DurationConverter {
    @TypeConverter
    fun valueToDuration(value: Long?): Duration? {
        return value?.milliseconds
    }

    @TypeConverter
    fun durationToValue(value: Duration?): Long? {
        return value?.inWholeMilliseconds
    }
}