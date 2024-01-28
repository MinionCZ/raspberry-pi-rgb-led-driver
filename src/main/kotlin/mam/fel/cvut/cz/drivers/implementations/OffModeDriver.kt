package mam.fel.cvut.cz.drivers.implementations

import cz.fel.mam.ws2812.led.driver.Ws2812Driver
import cz.fel.mam.ws2812.led.driver.data.RgbColor
import mam.fel.cvut.cz.drivers.LedStripDriver

class OffModeDriver : LedStripDriver() {
    override fun execute(ws2812Driver: Ws2812Driver) {
        if (!lastRefreshPeriod.isTimeToRefresh(REFRESH_PERIOD_MS)) {
            return
        }
        ws2812Driver.updateStripColors(RgbColor(0, 0, 0).fillListWithColor(ws2812Driver.numberOfLeds))
    }


    companion object {
        private const val REFRESH_PERIOD_MS = 50L
    }

}