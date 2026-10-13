package fi.niemijoonas.gymtracker.core.data

import fi.niemijoonas.gymtracker.core.data.workouts.todayBounds
import java.time.Instant
import java.time.ZoneId
import org.junit.Assert.assertEquals
import org.junit.Test

class TodayBoundsTest {
    @Test
    fun today_usesLocalDateRatherThanUtcDate() {
        val (start, end) = todayBounds(Instant.parse("2026-10-12T22:30:00Z"), ZoneId.of("Europe/Helsinki"))
        assertEquals("2026-10-12T21:00:00Z", start.toString())
        assertEquals("2026-10-13T21:00:00Z", end.toString())
    }

    @Test
    fun daylightSavingStart_hasTwentyThreeHourDay() {
        val (start, end) = todayBounds(Instant.parse("2026-03-29T12:00:00Z"), ZoneId.of("Europe/Helsinki"))
        assertEquals(23 * 60 * 60 * 1000L, end.toEpochMilliseconds() - start.toEpochMilliseconds())
    }

    @Test
    fun daylightSavingEnd_hasTwentyFiveHourDay() {
        val (start, end) = todayBounds(Instant.parse("2026-10-25T12:00:00Z"), ZoneId.of("Europe/Helsinki"))
        assertEquals(25 * 60 * 60 * 1000L, end.toEpochMilliseconds() - start.toEpochMilliseconds())
    }
}
