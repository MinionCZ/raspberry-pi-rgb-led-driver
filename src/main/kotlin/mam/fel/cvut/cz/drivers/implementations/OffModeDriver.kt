package mam.fel.cvut.cz.drivers.implementations

import cz.fel.mam.ws2812.led.driver.data.RgbColor
import mam.fel.cvut.cz.drivers.DriverPayload
import mam.fel.cvut.cz.drivers.LedStripDriver

internal class OffModeDriver : LedStripDriver() {
    override fun createPayloadForDriver(): DriverPayload {
        if (!lastRefreshPeriod.isTimeToRefresh(REFRESH_PERIOD_MS)) {
            return DriverPayload.EMPTY
        }
        return DriverPayload.fillWithColor(RgbColor(0, 0, 0), programSettings.numberOfLeds)
    }


    companion object {
        private const val REFRESH_PERIOD_MS = 50L
    }

}