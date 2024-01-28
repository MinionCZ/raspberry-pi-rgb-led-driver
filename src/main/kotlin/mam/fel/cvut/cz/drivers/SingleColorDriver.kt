package mam.fel.cvut.cz.drivers

import cz.fel.mam.ws2812.led.driver.Ws2812Driver
import java.time.Instant
import mam.fel.cvut.cz.plugins.model.SingleColorSettings

class SingleColorDriver : LedStripDriver {

    private val settings = SingleColorSettings.loadFromFile()
    private var lastRefreshPeriod: Instant = Instant.MIN

    override fun execute(ws2812Driver: Ws2812Driver) {
        if (!lastRefreshPeriod.isTimeToRefresh(REFRESH_PERIOD_MS)) {
            return
        }
        val colorToShow = settings.color.toRgbColor()
        ws2812Driver.updateStripColors(colorToShow.fillListWithColor(ws2812Driver.numberOfLeds))
    }


    companion object {
        private const val REFRESH_PERIOD_MS = 50L
    }


}