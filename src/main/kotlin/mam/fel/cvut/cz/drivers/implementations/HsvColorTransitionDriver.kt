package mam.fel.cvut.cz.drivers.implementations

import cz.fel.mam.ws2812.led.driver.Ws2812Driver
import cz.fel.mam.ws2812.led.driver.data.HsvColor
import mam.fel.cvut.cz.drivers.LedStripDriver
import mam.fel.cvut.cz.plugins.model.HsvColorsTransitionSettings

class HsvColorTransitionDriver : LedStripDriver() {

    private val settings: HsvColorsTransitionSettings = HsvColorsTransitionSettings.loadFromFile()
    private var step: Int = 0
    private var rising: Boolean = true
    private var currentColor: HsvColor = HsvColor(0.0, 1.0, 0.0)
    override fun execute(ws2812Driver: Ws2812Driver) {
        val stepPeriod = settings.colorTransitionTime.calculateStepPeriod()
        if (!this.lastRefreshPeriod.isTimeToRefresh(stepPeriod)) {
            return
        }
        if (handleRising(ws2812Driver)) {
            return
        }

    }

    private fun Int.calculateStepPeriod(): Long = this.div(NUMBER_OF_STEPS).toLong()

    private fun handleRising(ws2812Driver: Ws2812Driver): Boolean {
        if (!rising) {
            return false
        }
        if (step == MAX_STEP) {
            rising = false
            return false
        }
        step++
        currentColor = currentColor.createColorWithUpdatedValuesBy(0.0, 0.0, STEP_VALUE_UPDATE)
        ws2812Driver.fillStripWithColor(currentColor)
        return true
    }


    companion object {
        private const val NUMBER_OF_STEPS = 200
        private const val MAX_STEP = 100
        private const val STEP_VALUE_UPDATE = 0.01
    }

}