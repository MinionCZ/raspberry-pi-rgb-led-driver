package mam.fel.cvut.cz.drivers

import cz.fel.mam.ws2812.led.driver.Ws2812Driver
import cz.fel.mam.ws2812.led.driver.data.RgbColor
import java.time.Instant
import java.time.temporal.ChronoUnit
import mam.fel.cvut.cz.drivers.implementations.OffModeDriver
import mam.fel.cvut.cz.drivers.implementations.SingleColorDriver
import mam.fel.cvut.cz.plugins.model.DeviceMode

abstract class LedStripDriver {

    protected var lastRefreshPeriod: Instant = Instant.MIN

    abstract fun execute(ws2812Driver: Ws2812Driver)
    fun Instant.isTimeToRefresh(refreshPeriod: Long): Boolean {
        val currentInstant = Instant.now()
        val lastRefreshWithPeriod = this.plus(refreshPeriod, ChronoUnit.MILLIS)
        return currentInstant >= lastRefreshWithPeriod
    }

    fun RgbColor.fillListWithColor(length: Int): List<RgbColor> = List(length) { this }

}


internal fun buildDriverForMode(deviceMode: DeviceMode): LedStripDriver {
    return when (deviceMode) {
        DeviceMode.SINGLE_COLOR -> SingleColorDriver()
        DeviceMode.RAINBOW -> TODO()
        DeviceMode.PULSING_RANDOM_COLORS -> TODO()
        DeviceMode.PULSING_SELECTED_COLORS -> TODO()
        DeviceMode.RANDOM_COLOR_TRANSITION -> TODO()
        DeviceMode.SELECTED_COLORS_TRANSITION -> TODO()
        DeviceMode.OFF -> OffModeDriver()
    }
}