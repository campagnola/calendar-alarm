package com.example.calendaralarm

import org.junit.Assert.assertEquals
import org.junit.Test

class EventFilterTest {

    @Test fun `advance timings describe a negative advance as after`() {
        assertEquals("30 min after start", describeAdvance(-30, relativeToEnd = false))
        assertEquals("10 min before end", describeAdvance(10, relativeToEnd = true))
        assertEquals("at start", describeAdvance(0, relativeToEnd = false))
    }
}
