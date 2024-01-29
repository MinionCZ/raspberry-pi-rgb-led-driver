package mam.fel.cvut.cz.dto

import io.ktor.server.plugins.requestvalidation.ValidationResult
import kotlinx.serialization.Serializable
import mam.fel.cvut.cz.model.Color

@Serializable
data class ColorDto(private val red: Int, private val green: Int, private val blue: Int) : Validateble {
    override fun validate(): ValidationResult {
        red.validateAcceptableRange("red", COLOR_RANGE)
        green.validateAcceptableRange("green", COLOR_RANGE)
        blue.validateAcceptableRange("blue", COLOR_RANGE)
        return ValidationResult.Valid
    }


    fun toModel(): Color = Color(red, green, blue)

    companion object {
        private val COLOR_RANGE = 0..255
    }


}