package mam.fel.cvut.cz.drivers.implementations

import mam.fel.cvut.cz.drivers.DriverPayload
import mam.fel.cvut.cz.drivers.LedStripDriver
import mam.fel.cvut.cz.plugins.model.SingleColorSettings

internal class SingleColorDriver : LedStripDriver() {

    private val settings = SingleColorSettings.loadFromFile()
    override val refreshPeriod: Long
        get() = REFRESH_PERIOD_MS

    override fun generatePayload(): DriverPayload {
        val colorToShow = settings.color.toRgbColor()
        return DriverPayload.fillWithColor(colorToShow, programSettings.numberOfLeds)
    }


    companion object {
        private const val REFRESH_PERIOD_MS = 50L
    }


}