package mam.fel.cvut.cz.dto

import io.ktor.server.plugins.requestvalidation.ValidationResult
import mam.fel.cvut.cz.model.DeviceMode
import mam.fel.cvut.cz.model.ProgramSettings


data class ProgramSettingsDto(val activeMode: DeviceMode, val numberOfLeds: Int) : Validateble {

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
