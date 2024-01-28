package mam.fel.cvut.cz.drivers.implementations

import cz.fel.mam.ws2812.led.driver.data.HsvColor
import mam.fel.cvut.cz.drivers.DriverPayload
import mam.fel.cvut.cz.drivers.LedStripDriver
import mam.fel.cvut.cz.plugins.model.HsvColorsTransitionSettings

internal class HsvColorTransitionDriver : LedStripDriver() {

    private val settings: HsvColorsTransitionSettings = HsvColorsTransitionSettings.loadFromFile()
    private var step: Int = 0
    private var rising: Boolean = true
    private var currentColor: HsvColor = HsvColor(0.0, 1.0, 0.0)
    override fun createPayloadForDriver(): DriverPayload {
        val stepPeriod = settings.colorTransitionTime.calculateStepPeriod()
        if (!this.lastRefreshPeriod.isTimeToRefresh(stepPeriod)) {
            return DriverPayload.EMPTY
        }
        val handledRisingPayload = handleRising()
        if (handledRisingPayload != null) {
            return handledRisingPayload
        }
        return handleFalling()
    }

    private fun Int.calculateStepPeriod(): Long = this.div(NUMBER_OF_STEPS).toLong()

    private fun handleRising(): DriverPayload? {
        if (!rising) {
            return null
        }
        if (step == MAX_STEP) {
            rising = false
            return null
        }
        step++
        currentColor = currentColor.createColorWithUpdatedValuesBy(0.0, 0.0, STEP_VALUE_UPDATE)
        return DriverPayload.fillWithColor(currentColor, programSettings.numberOfLeds)
    }

    private fun handleFalling(): DriverPayload {
        if (step == 0) {
            rising = true
            currentColor = currentColor
                .createColorWithUpdatedValuesBy(h = settings.hsvStep, s = 0.0, v = 0.0, allowHueModulation = true)
            return DriverPayload.fillWithColor(currentColor, programSettings.numberOfLeds)
        }
        currentColor = currentColor.createColorWithUpdatedValuesBy(0.0, 0.0, STEP_VALUE_UPDATE * -1)
        step--
        return DriverPayload.fillWithColor(currentColor, programSettings.numberOfLeds)
    }


    companion object {
        private const val NUMBER_OF_STEPS = 200
        private const val MAX_STEP = 100
        private const val STEP_VALUE_UPDATE = 0.01
    }

}