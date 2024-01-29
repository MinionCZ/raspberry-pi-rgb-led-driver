package mam.fel.cvut.cz.drivers

import cz.fel.mam.ws2812.led.driver.data.Color
import java.time.Instant
import java.time.temporal.ChronoUnit
import mam.fel.cvut.cz.drivers.implementations.HsvColorsTransitionDriver
import mam.fel.cvut.cz.drivers.implementations.HsvPulsingDriver
import mam.fel.cvut.cz.drivers.implementations.OffModeDriver
import mam.fel.cvut.cz.drivers.implementations.RainbowDriver
import mam.fel.cvut.cz.drivers.implementations.SelectedColorsPulsingDriver
import mam.fel.cvut.cz.drivers.implementations.SelectedColorsTransitionDriver
import mam.fel.cvut.cz.drivers.implementations.SingleColorDriver
import mam.fel.cvut.cz.plugins.model.DeviceMode
import mam.fel.cvut.cz.plugins.model.ProgramSettings
import mam.fel.cvut.cz.plugins.model.SelectedColorsTransitionSettings

internal abstract class LedStripDriver {

    private var lastRefreshPeriod: Instant = Instant.MIN
    protected val programSettings: ProgramSettings = ProgramSettings.loadFromFile()
    protected abstract val refreshPeriod: Long

    protected abstract fun generatePayload(): DriverPayload

    fun createPayloadForDriver(): DriverPayload {
        if (!lastRefreshPeriod.isTimeToRefresh(refreshPeriod)) {
            return DriverPayload.EMPTY
        }
        lastRefreshPeriod = Instant.now()
        return generatePayload()
    }

    private fun Instant.isTimeToRefresh(refreshPeriod: Long): Boolean {
        val currentInstant = Instant.now()
        val lastRefreshWithPeriod = this.plus(refreshPeriod, ChronoUnit.MILLIS)
        return currentInstant >= lastRefreshWithPeriod
    }
}

internal data class DriverPayload(val sendPayloadToStrip: Boolean, val payload: List<Color> = emptyList()) {
    companion object {
        val EMPTY = DriverPayload(false)
        fun fillWithColor(color: Color, stripLength: Int): DriverPayload {
            return DriverPayload(true, List(stripLength) { color })
        }
    }
}


internal fun buildDriverForMode(deviceMode: DeviceMode): LedStripDriver {
    return when (deviceMode) {
        DeviceMode.SINGLE_COLOR -> SingleColorDriver()
        DeviceMode.RAINBOW -> RainbowDriver()
        DeviceMode.PULSING_HSV_COLORS -> HsvPulsingDriver()
        DeviceMode.PULSING_SELECTED_COLORS -> SelectedColorsPulsingDriver()
        DeviceMode.HSV_COLOR_TRANSITION -> HsvColorsTransitionDriver()
        DeviceMode.SELECTED_COLORS_TRANSITION -> SelectedColorsTransitionDriver()
        DeviceMode.OFF -> OffModeDriver()
    }
}