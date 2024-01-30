package mam.fel.cvut.cz.drivers.implementations

import cz.fel.mam.ws2812.led.driver.data.HsvColor
import mam.fel.cvut.cz.drivers.DriverPayload
import mam.fel.cvut.cz.drivers.LedStripDriver
import mam.fel.cvut.cz.model.HsvColorsTransitionSettings
import mam.fel.cvut.cz.model.SelectedColorsTransitionSettings

internal abstract class TransitionDriver : LedStripDriver() {


    protected abstract var actualColor: HsvColor
    protected abstract var nextColor: HsvColor
    private lateinit var hsvStep: HsvColor.ColorDifference
    private var step: Long = 0

    protected fun init() {
        hsvStep = calculateHsvStep()
    }


    protected abstract fun updateColors()
    override fun generatePayload(): DriverPayload {
        if (step == NUMBER_OF_TRANSITION_STEPS) {
            step = 0
            updateColors()
            hsvStep = calculateHsvStep()
        }
        val colorForLedStrip = actualColor.createColorWithChangedCappedValuesBy(
            h = hsvStep.hueDifference.times(step),
            s = hsvStep.saturationDifference.times(step),
            v = hsvStep.valueDifference.times(step)
        )
        step++
        return DriverPayload.fillWithColor(colorForLedStrip, programSettings.numberOfLeds)
    }


    private fun calculateHsvStep(): HsvColor.ColorDifference {
        val diff = actualColor.calculateDifferenceBetweenColors(nextColor)
        return HsvColor.ColorDifference(
            saturationDifference = diff.saturationDifference.div(NUMBER_OF_TRANSITION_STEPS),
            valueDifference = diff.valueDifference.div(
                NUMBER_OF_TRANSITION_STEPS
            ),
            hueDifference = diff.hueDifference.div(NUMBER_OF_TRANSITION_STEPS)
        )
    }


    companion object {
        internal const val NUMBER_OF_TRANSITION_STEPS = 100L
    }
}

internal class HsvColorsTransitionDriver : TransitionDriver() {
    private val settings: HsvColorsTransitionSettings = HsvColorsTransitionSettings.loadFromFile()
    override val refreshPeriod: Long = settings.colorTransitionTime.div(NUMBER_OF_TRANSITION_STEPS)
    override var actualColor: HsvColor = HsvColor(h = 0.0, s = settings.saturation, v = settings.value)
    override var nextColor: HsvColor = actualColor.createColorWithChangedCappedValuesBy(settings.hueStep, .0, .0)

    init {
        init()
    }

    override fun updateColors() {
        actualColor = nextColor
        nextColor = nextColor.createColorWithChangedCappedValuesBy(
            h = settings.hueStep,
            s = .0,
            v = .0,
            allowHueModulation = true
        )
    }
}

internal class SelectedColorsTransitionDriver : TransitionDriver() {
    private val settings: SelectedColorsTransitionSettings = SelectedColorsTransitionSettings.loadFromFile()
    override val refreshPeriod: Long = settings.colorTransitionTime.div(NUMBER_OF_TRANSITION_STEPS)
    override var actualColor: HsvColor = settings.colors.first().toRgbColor().toHsvColor()
    override var nextColor: HsvColor = settings.colors[1].toRgbColor().toHsvColor()
    private var actualColorIndex: Int = 0

    init {
        init()
    }

    override fun updateColors() {
        actualColorIndex = (actualColorIndex + 1).mod(settings.colors.size)
        actualColor = settings.colors[actualColorIndex].toRgbColor().toHsvColor()
        val nextColorIndex = (actualColorIndex + 1).mod(settings.colors.size)
        nextColor = settings.colors[nextColorIndex].toRgbColor().toHsvColor()
    }
}

