package mam.fel.cvut.cz.drivers.implementations

import cz.fel.mam.ws2812.led.driver.Ws2812Driver
import mam.fel.cvut.cz.drivers.LedStripDriver
import mam.fel.cvut.cz.plugins.model.SingleColorSettings

class SingleColorDriver : LedStripDriver() {

    private val settings = SingleColorSettings.loadFromFile()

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