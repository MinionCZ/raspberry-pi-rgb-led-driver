package mam.fel.cvut.cz.model

import cz.fel.mam.ws2812.led.driver.data.RgbColor
import kotlinx.serialization.Serializable
import mam.fel.cvut.cz.dto.ColorDto
import mam.fel.cvut.cz.dto.SerializableToDto

@Serializable
class Color(private val red: Int, private val green: Int, private val blue: Int) : SerializableToDto<ColorDto> {
    fun toRgbColor() = RgbColor(red, green, blue)
    override fun toDto(): ColorDto = ColorDto(red, green, blue)
}

