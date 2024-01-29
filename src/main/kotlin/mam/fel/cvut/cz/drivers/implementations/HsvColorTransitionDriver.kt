package mam.fel.cvut.cz.drivers.implementations

import cz.fel.mam.ws2812.led.driver.data.HsvColor
import mam.fel.cvut.cz.drivers.DriverPayload
import mam.fel.cvut.cz.drivers.LedStripDriver
import mam.fel.cvut.cz.plugins.model.HsvColorsTransitionSettings

internal class HsvColorTransitionDriver : LedStripDriver() {

    private val settings: HsvColorsTransitionSettings = HsvColorsTransitionSettings.loadFromFile()
    override val refreshPeriod: Long = settings.colorTransitionTime.div(NUMBER_OF_TRANSITION_STEPS)
    private var actualColor: HsvColor = HsvColor(h = 0.0, s = settings.saturation, v = settings.value)
    private var nextColor: HsvColor = actualColor.createColorWithUpdatedValuesBy(settings.hsvStep, .0, .0)
    private var hsvStep: HsvColor = calculateHsvStep()
    private var step: Long = 0

    override fun generatePayload(): DriverPayload {
        if (step == NUMBER_OF_TRANSITION_STEPS) {
            step = 0
            actualColor = nextColor
            nextColor = nextColor.createColorWithUpdatedValuesBy(h = settings.hsvStep, s = .0, v = .0)
            hsvStep = calculateHsvStep()
        }
        val colorForLedStrip = actualColor.createColorWithUpdatedValuesBy(
            h = hsvStep.h.times(step),
            s = hsvStep.s.times(step),
            v = hsvStep.v.times(step)
        )
        return DriverPayload.fillWithColor(colorForLedStrip, programSettings.numberOfLeds)
    }


    private fun calculateHsvStep(): HsvColor = actualColor.calculateDifferenceBetweenColors(nextColor).apply {
        this.h.div(NUMBER_OF_TRANSITION_STEPS)
        this.s.div(NUMBER_OF_TRANSITION_STEPS)
        this.v.div(NUMBER_OF_TRANSITION_STEPS)
    }


    companion object {
        private const val NUMBER_OF_TRANSITION_STEPS = 100L
    }
}