package mam.fel.cvut.cz.drivers.implementations

import mam.fel.cvut.cz.drivers.DriverPayload
import mam.fel.cvut.cz.drivers.LedStripDriver
import mam.fel.cvut.cz.plugins.model.RainbowSettings

internal class RainbowDriver : LedStripDriver() {

    private val settings: RainbowSettings = RainbowSettings.loadFromFile()
    private var startingLedIndex: Int = 0
    override val refreshPeriod: Long
        get() = settings.stepDelay

    override fun generatePayload(): DriverPayload = DriverPayload.EMPTY


}