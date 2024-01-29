package mam.fel.cvut.cz.dto

import io.ktor.server.plugins.requestvalidation.ValidationResult
import kotlinx.serialization.Serializable
import mam.fel.cvut.cz.exceptions.BadRequestException
import mam.fel.cvut.cz.model.Color

@Serializable
data class ColorDto(private val red: Int, private val green: Int, private val blue: Int) : SerializableToModel<Color> {
    fun validate(): ValidationResult {
        red.validateColorRange("red")
        green.validateColorRange("green")
        blue.validateColorRange("blue")
        return ValidationResult.Valid
    }


    private fun Int.validateColorRange(paramName: String) {
        if (this !in COLOR_RANGE) {
            throw BadRequestException(
                "Color parameter with name $paramName must be inside range $COLOR_RANGE but was $this"
            )
        }
    }


    companion object {
        private val COLOR_RANGE = 0..255
    }

    override fun toModel(): Color = Color(red, green, blue)
}