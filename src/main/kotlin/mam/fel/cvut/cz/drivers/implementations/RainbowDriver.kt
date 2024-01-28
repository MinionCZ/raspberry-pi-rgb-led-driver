package mam.fel.cvut.cz.drivers.implementations

import cz.fel.mam.ws2812.led.driver.data.Color
import cz.fel.mam.ws2812.led.driver.data.HsvColor
import mam.fel.cvut.cz.drivers.DriverPayload
import mam.fel.cvut.cz.drivers.LedStripDriver
import mam.fel.cvut.cz.plugins.model.RainbowSettings

internal class RainbowDriver : LedStripDriver() {

    private val settings: RainbowSettings = RainbowSettings.loadFromFile()
    private var offset: Int = 0
    private val rainbow = generateHsvRainbow()
    override val refreshPeriod: Long
        get() = settings.stepDelay

    override fun generatePayload(): DriverPayload {
        val payload = rainbow.rotateRainbowByOffset(offset)
        offset = offset.plus(1).mod(programSettings.numberOfLeds)
        return DriverPayload(true, payload)
    }


    private fun generateHsvRainbow(): List<Color> {
        val hsvStep = HSV_MAX_H.div(programSettings.numberOfLeds)
        return List(programSettings.numberOfLeds) {
            val h = hsvStep.times(it)
            HsvColor(h, settings.saturation, settings.value)
        }
    }

    private fun List<Color>.rotateRainbowByOffset(offset: Int): List<Color> {
        val colorsBeforeOffset: MutableList<Color> = mutableListOf()
        val colorsAfterOffset: MutableList<Color> = mutableListOf()
        this.forEachIndexed { index, element ->
            if (index < offset) {
                colorsBeforeOffset.add(element)
            } else {
                colorsAfterOffset.add(element)
            }
        }
        return colorsAfterOffset + colorsBeforeOffset
    }

    companion object {
        private const val HSV_MAX_H = 360.0
    }
}