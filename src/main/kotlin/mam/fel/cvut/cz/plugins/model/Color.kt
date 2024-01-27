package mam.fel.cvut.cz.plugins.model

import cz.fel.mam.ws2812.led.driver.data.RgbColor
import kotlinx.serialization.Serializable

@Serializable
open class Color(val red: Int, val green: Int, val blue: Int) {
    fun toRgbColor() = RgbColor(red, green, blue)

}

