package mam.fel.cvut.cz.drivers.implementations

import cz.fel.mam.ws2812.led.driver.data.HsvColor
import mam.fel.cvut.cz.drivers.DriverPayload
import mam.fel.cvut.cz.drivers.LedStripDriver
import mam.fel.cvut.cz.plugins.model.HsvColorsPulsingSettings
import mam.fel.cvut.cz.plugins.model.SelectedColorsPulsingSettings

internal abstract class PulsingDriver : LedStripDriver() {

    private var step: Int = 0
    private var rising: Boolean = true
    protected abstract var currentColor: HsvColor

    protected abstract fun updateCurrentColor()


    override fun generatePayload() = handleRising() ?: handleFalling()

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
            updateCurrentColor()
            return DriverPayload.fillWithColor(currentColor, programSettings.numberOfLeds)
        }
        currentColor = currentColor.createColorWithUpdatedValuesBy(0.0, 0.0, STEP_VALUE_UPDATE * -1)
        step--
        return DriverPayload.fillWithColor(currentColor, programSettings.numberOfLeds)
    }


    companion object {
        internal const val NUMBER_OF_STEPS = 200
        private const val MAX_STEP = 100
        private const val STEP_VALUE_UPDATE = 0.01
    }

}

internal class HsvPulsingDriver : PulsingDriver() {
    private val settings: HsvColorsPulsingSettings = HsvColorsPulsingSettings.loadFromFile()
    override val refreshPeriod: Long = settings.colorPulseTime.div(NUMBER_OF_STEPS)
    override var currentColor: HsvColor = HsvColor(h = 0.0, s = settings.saturation, v = settings.value)
    override fun updateCurrentColor() {
        currentColor = currentColor.createColorWithUpdatedValuesBy(
            h = settings.hsvStep,
            s = 0.0,
            v = 0.0,
            allowHueModulation = true
        )
    }
}

internal class SelectedColorsPulsingDriver : PulsingDriver() {
    private val settings: SelectedColorsPulsingSettings = SelectedColorsPulsingSettings.loadFromFile()
    private var actualColorIndex: Int = 0
    override var currentColor: HsvColor = settings.colors.first().toRgbColor().toHsvColor()
    override val refreshPeriod: Long = settings.colorPulseTime.div(NUMBER_OF_STEPS)
    override fun updateCurrentColor() {
        actualColorIndex = (actualColorIndex + 1).mod(settings.colors.size)
        currentColor = settings.colors[actualColorIndex].toRgbColor().toHsvColor()
    }
}