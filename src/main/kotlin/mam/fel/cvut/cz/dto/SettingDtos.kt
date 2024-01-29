package mam.fel.cvut.cz.dto

import cz.fel.mam.ws2812.led.driver.Ws2812Driver
import cz.fel.mam.ws2812.led.driver.data.HsvColor
import io.ktor.server.plugins.requestvalidation.ValidationResult
import kotlinx.serialization.Serializable
import mam.fel.cvut.cz.model.DeviceMode
import mam.fel.cvut.cz.model.HsvColorsPulsingSettings
import mam.fel.cvut.cz.model.HsvColorsTransitionSettings
import mam.fel.cvut.cz.model.ProgramSettings
import mam.fel.cvut.cz.model.RainbowSettings
import mam.fel.cvut.cz.model.SelectedColorsPulsingSettings
import mam.fel.cvut.cz.model.SelectedColorsTransitionSettings
import mam.fel.cvut.cz.model.SingleColorSettings


@Serializable
data class ProgramSettingsDto(val activeMode: DeviceMode, val numberOfLeds: Int) : Validate {

    override fun validate(): ValidationResult {
        numberOfLeds.validateAcceptableRange("numberOfLeds", Ws2812Driver.NUMBER_OF_LEDS_RANGE)
        return ValidationResult.Valid
    }

    companion object {
        fun fromModel(programSettings: ProgramSettings) =
            ProgramSettingsDto(programSettings.activeMode, programSettings.numberOfLeds)
    }
}

@Serializable
class SingleColorSettingsDto(val color: ColorDto) : Validate {
    override fun validate(): ValidationResult {
        return color.validate()
    }

    companion object {
        fun fromModel(singleColorSettings: SingleColorSettings) =
            SingleColorSettingsDto(color = singleColorSettings.color.toDto())
    }
}


@Serializable
class RainbowSettingsDto(
    val stepDelay: Long,
    val saturation: Double,
    val value: Double,
) : Validate {
    override fun validate(): ValidationResult {
        stepDelay.mustBePositive("stepDelay")
        saturation.validateAcceptableRange("saturation", HsvColor.SATURATION_AND_VALUE_RANGE)
        value.validateAcceptableRange("value", HsvColor.SATURATION_AND_VALUE_RANGE)
        return ValidationResult.Valid
    }

    companion object {
        fun fromModel(rainbowSettings: RainbowSettings) =
            RainbowSettingsDto(
                stepDelay = rainbowSettings.stepDelay,
                saturation = rainbowSettings.saturation,
                value = rainbowSettings.value
            )
    }
}

@Serializable
class HsvColorsTransitionSettingsDto(
    val colorTransitionTime: Long,
    val hueStep: Double,
    val saturation: Double,
    val value: Double,
) : Validate {
    override fun validate(): ValidationResult {
        colorTransitionTime.mustBePositive("colorTransitionTime")
        hueStep.validateAcceptableRange("hueStep", HsvColor.HUE_RANGE)
        saturation.validateAcceptableRange("saturation", HsvColor.SATURATION_AND_VALUE_RANGE)
        value.validateAcceptableRange("value", HsvColor.SATURATION_AND_VALUE_RANGE)
        return ValidationResult.Valid
    }

    companion object {
        fun fromModel(hsvColorsTransitionSettings: HsvColorsTransitionSettings) = HsvColorsTransitionSettingsDto(
            colorTransitionTime = hsvColorsTransitionSettings.colorTransitionTime,
            value = hsvColorsTransitionSettings.value,
            hueStep = hsvColorsTransitionSettings.hueStep,
            saturation = hsvColorsTransitionSettings.saturation,
        )
    }

}

@Serializable
class HsvColorsPulsingSettingsDto(
    val colorPulseTime: Long,
    val hueStep: Double,
    val saturation: Double,
    val value: Double,
) :
    Validate {
    override fun validate(): ValidationResult {
        colorPulseTime.mustBePositive("colorTransitionTime")
        hueStep.validateAcceptableRange("hueStep", HsvColor.HUE_RANGE)
        saturation.validateAcceptableRange("saturation", HsvColor.SATURATION_AND_VALUE_RANGE)
        value.validateAcceptableRange("value", HsvColor.SATURATION_AND_VALUE_RANGE)
        return ValidationResult.Valid
    }

    companion object {
        fun fromModel(hsvColorsPulsingSettings: HsvColorsPulsingSettings) = HsvColorsPulsingSettingsDto(
            colorPulseTime = hsvColorsPulsingSettings.colorPulseTime,
            value = hsvColorsPulsingSettings.value,
            hueStep = hsvColorsPulsingSettings.hueStep,
            saturation = hsvColorsPulsingSettings.saturation,
        )
    }
}

@Serializable
class SelectedColorsTransitionSettingsDto(
    val colorTransitionTime: Long,
    val colors: List<ColorDto>,
) : Validate {
    override fun validate(): ValidationResult {
        colorTransitionTime.mustBePositive("colorTransitionTime")
        colors.validateMinimalSize("colors", MINIMUM_NUMBER_OF_COLORS)
        colors.forEach {
            it.validate()
        }
        return ValidationResult.Valid
    }

    companion object {
        private const val MINIMUM_NUMBER_OF_COLORS = 2
        fun fromModel(selectedColorsTransitionSettings: SelectedColorsTransitionSettings) =
            SelectedColorsTransitionSettingsDto(
                colorTransitionTime = selectedColorsTransitionSettings.colorTransitionTime,
                colors = selectedColorsTransitionSettings.colors.map { it.toDto() })

    }

}

@Serializable
class SelectedColorsPulsingSettingsDto(
    val colorPulseTime: Long,
    val colors: List<ColorDto>,
) : Validate {

    override fun validate(): ValidationResult {
        colorPulseTime.mustBePositive("colorPulseTime")
        colors.validateMinimalSize("colors", MINIMUM_NUMBER_OF_COLORS)
        colors.forEach { it.validate() }
        return ValidationResult.Valid
    }

    companion object {
        private const val MINIMUM_NUMBER_OF_COLORS = 1
        fun fromModel(selectedColorsPulsingSettings: SelectedColorsPulsingSettings) = SelectedColorsPulsingSettingsDto(
            colorPulseTime = selectedColorsPulsingSettings.colorPulseTime,
            colors = selectedColorsPulsingSettings.colors.map { it.toDto() }
        )
    }
}


