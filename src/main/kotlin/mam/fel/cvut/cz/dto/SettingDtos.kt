package mam.fel.cvut.cz.dto

import cz.fel.mam.ws2812.led.driver.data.HsvColor
import io.ktor.server.plugins.requestvalidation.ValidationResult
import kotlinx.serialization.Serializable
import mam.fel.cvut.cz.model.DeviceMode
import mam.fel.cvut.cz.model.ProgramSettings


data class ProgramSettingsDto(val activeMode: DeviceMode, val numberOfLeds: Int) : Validate {

    override fun validate(): ValidationResult {
        numberOfLeds.validateAcceptableRange("numberOfLeds", NUMBER_OF_LEDS_RANGE)
        return ValidationResult.Valid
    }

    companion object {
        private val NUMBER_OF_LEDS_RANGE = 0..1000
        fun fromModel(programSettings: ProgramSettings) =
            ProgramSettingsDto(programSettings.activeMode, programSettings.numberOfLeds)
    }
}

@Serializable
class RainbowSettingsDto private constructor(
    var stepDelay: Long,
    var saturation: Double,
    var value: Double,
) : Validate {
    override fun validate(): ValidationResult {
        stepDelay.mustBePositive("stepDelay")
        saturation.validateAcceptableRange("saturation", HsvColor.SATURATION_AND_VALUE_RANGE)
        value.validateAcceptableRange("value", HsvColor.SATURATION_AND_VALUE_RANGE)
        return ValidationResult.Valid
    }
}










