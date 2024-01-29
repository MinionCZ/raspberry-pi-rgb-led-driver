package mam.fel.cvut.cz.dto

import cz.fel.mam.ws2812.led.driver.Ws2812Driver
import cz.fel.mam.ws2812.led.driver.data.HsvColor
import io.ktor.server.plugins.requestvalidation.ValidationResult
import kotlinx.serialization.Serializable
import mam.fel.cvut.cz.model.DeviceMode
import mam.fel.cvut.cz.model.HsvColorsTransitionSettings
import mam.fel.cvut.cz.model.ProgramSettings
import mam.fel.cvut.cz.model.RainbowSettings
import mam.fel.cvut.cz.model.SingleColorSettings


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








