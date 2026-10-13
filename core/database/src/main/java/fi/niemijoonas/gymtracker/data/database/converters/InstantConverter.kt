package fi.niemijoonas.gymtracker.data.database.converters

import androidx.room.TypeConverter
import kotlin.time.Instant

class InstantConverter {
    @TypeConverter
    fun valueToTimestamp(value: Long?): Instant? {
        return value?.let { Instant.fromEpochMilliseconds(it) }
    }

    @TypeConverter
    fun timestampToValue(value: Instant?): Long? {
        return value?.toEpochMilliseconds()
    }
}