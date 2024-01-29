package mam.fel.cvut.cz.dto

import cz.fel.mam.ws2812.led.driver.data.RgbColor
import io.ktor.server.plugins.requestvalidation.ValidationResult
import kotlinx.serialization.Serializable
import mam.fel.cvut.cz.model.Color

@Serializable
data class ColorDto(private val red: Int, private val green: Int, private val blue: Int) : Validate {
    override fun validate(): ValidationResult {
        red.validateAcceptableRange("red", RgbColor.RGB_VALUE_RANGE)
        green.validateAcceptableRange("green", RgbColor.RGB_VALUE_RANGE)
        blue.validateAcceptableRange("blue", RgbColor.RGB_VALUE_RANGE)
        return ValidationResult.Valid
    }


    fun toModel(): Color = Color(red, green, blue)

}