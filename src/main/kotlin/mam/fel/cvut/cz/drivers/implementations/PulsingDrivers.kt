package mam.fel.cvut.cz.drivers.implementations

import cz.fel.mam.ws2812.led.driver.data.HsvColor
import mam.fel.cvut.cz.drivers.DriverPayload
import mam.fel.cvut.cz.drivers.LedStripDriver
import mam.fel.cvut.cz.model.HsvColorsPulsingSettings
import mam.fel.cvut.cz.model.SelectedColorsPulsingSettings

internal abstract class PulsingDriver() : LedStripDriver() {

    private var step: Int = 0
    private var rising: Boolean = true
    protected abstract fun getNextColor(): HsvColor
    private var stepValueUpdate: Double = 0.0
    private lateinit var currentlyShownColor: HsvColor

    protected fun init() {
        updateColor()
    }


    private fun updateColor() {
        currentlyShownColor = getNextColor()
        stepValueUpdate = currentlyShownColor.v.div(MAX_STEP)
        currentlyShownColor = currentlyShownColor.createColorWithChangedCappedValuesBy(0.0, 0.0, -1 * currentlyShownColor.v)
    }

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
        currentlyShownColor = currentlyShownColor.createColorWithChangedCappedValuesBy(0.0, 0.0, stepValueUpdate)
        return DriverPayload.fillWithColor(currentlyShownColor, programSettings.numberOfLeds)
    }

    private fun handleFalling(): DriverPayload {
        if (step == 0) {
            rising = true
            updateColor()
            return DriverPayload.fillWithColor(currentlyShownColor, programSettings.numberOfLeds)
        }
        currentlyShownColor = currentlyShownColor.createColorWithChangedCappedValuesBy(0.0, 0.0, stepValueUpdate * -1)
        step--
        return DriverPayload.fillWithColor(currentlyShownColor, programSettings.numberOfLeds)
    }


    companion object {
        internal const val NUMBER_OF_STEPS = 200
        private const val MAX_STEP = 100
    }

}

internal class HsvPulsingDriver : PulsingDriver() {
    private val settings: HsvColorsPulsingSettings = HsvColorsPulsingSettings.loadFromFile()
    private var inited: Boolean = false
    private var currentlyShownColor: HsvColor = HsvColor(h = 0.0, s = settings.saturation, v = settings.value)
    override val refreshPeriod: Long = settings.colorPulseTime.div(NUMBER_OF_STEPS)

    init {
        init()
    }

    override fun getNextColor(): HsvColor {
        if (!inited) {
            inited = true
            return currentlyShownColor
        }
        currentlyShownColor = currentlyShownColor.createColorWithChangedCappedValuesBy(
            h = settings.hueStep,
            s = 0.0,
            v = 0.0,
            allowHueModulation = true
        )
        return currentlyShownColor
    }


}

internal class SelectedColorsPulsingDriver : PulsingDriver() {
    private val settings: SelectedColorsPulsingSettings = SelectedColorsPulsingSettings.loadFromFile()
    private var actualColorIndex: Int = 0
    override val refreshPeriod: Long = settings.colorPulseTime.div(NUMBER_OF_STEPS)
    private var inited: Boolean = false

    init {
        init()
    }

    override fun getNextColor(): HsvColor {
        if (!inited) {
            inited = true
            return settings.colors[actualColorIndex].toRgbColor().toHsvColor()
        }
        actualColorIndex = (actualColorIndex + 1).mod(settings.colors.size)
        return settings.colors[actualColorIndex].toRgbColor().toHsvColor()
    }


}