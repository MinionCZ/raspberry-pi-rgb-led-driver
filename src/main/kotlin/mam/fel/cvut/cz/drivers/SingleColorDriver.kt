package mam.fel.cvut.cz.drivers

import java.time.Instant
import mam.fel.cvut.cz.plugins.model.SingleColorSettings

class SingleColorDriver : LedStripDriver {

    private val settings = SingleColorSettings.loadFromFile()
    private var lastRefreshPeriod: Instant = Instant.MIN

    override fun execute() {
        if (!lastRefreshPeriod.isTimeToRefresh(REFRESH_PERIOD_MS)) {
            return
        }




    }


    companion object {
        private const val REFRESH_PERIOD_MS = 50L
    }


}