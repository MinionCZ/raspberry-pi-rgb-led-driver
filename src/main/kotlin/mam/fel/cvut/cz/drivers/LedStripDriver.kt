package mam.fel.cvut.cz.drivers

import java.time.Instant
import java.time.temporal.ChronoUnit

fun interface LedStripDriver {
    fun execute()
    fun Instant.isTimeToRefresh(refreshPeriod: Long): Boolean {
        val currentInstant = Instant.now()
        val lastRefreshWithPeriod = this.plus(refreshPeriod, ChronoUnit.MILLIS)
        return currentInstant >= lastRefreshWithPeriod
    }
}