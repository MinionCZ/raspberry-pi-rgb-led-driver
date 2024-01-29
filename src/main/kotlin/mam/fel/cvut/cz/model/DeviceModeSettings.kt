package mam.fel.cvut.cz.model

import kotlinx.serialization.Serializable
import mam.fel.cvut.cz.dto.HsvColorsPulsingSettingsDto
import mam.fel.cvut.cz.dto.HsvColorsTransitionSettingsDto
import mam.fel.cvut.cz.dto.RainbowSettingsDto
import mam.fel.cvut.cz.dto.SelectedColorsPulsingSettingsDto
import mam.fel.cvut.cz.dto.SelectedColorsTransitionSettingsDto
import mam.fel.cvut.cz.dto.SingleColorSettingsDto


@Serializable
class SingleColorSettings private constructor(var color: Color = Color(0, 0, 0)) : Savable {
    override fun save() = saveToFile(saveFileName)

    companion object : Readable {
        override val saveFileName: String = "single_color_status.json"
        override fun loadFromFile(): SingleColorSettings =
            loadFromFileOrSaveDefault(saveFileName, SingleColorSettings())

        fun fromDto(singleColorSettingsDto: SingleColorSettingsDto): SingleColorSettings =
            SingleColorSettings(singleColorSettingsDto.color.toModel())

    }
}

@Serializable
class RainbowSettings private constructor(
    var stepDelay: Long = 30,
    var saturation: Double = 1.0,
    var value: Double = 1.0
) : Savable {
    override fun save() = saveToFile(saveFileName)

    companion object : Readable {
        override val saveFileName: String = "rainbow_status.json"
        override fun loadFromFile(): RainbowSettings =
            loadFromFileOrSaveDefault(fileName = saveFileName, RainbowSettings())

        fun fromDto(rainbowSettingsDto: RainbowSettingsDto) = RainbowSettings(
            stepDelay = rainbowSettingsDto.stepDelay,
            saturation = rainbowSettingsDto.saturation,
            value = rainbowSettingsDto.value
        )
    }
}

@Serializable
class HsvColorsTransitionSettings private constructor(
    var colorTransitionTime: Long = 3000,
    var hueStep: Double = 20.0,
    var saturation: Double = 1.0,
    var value: Double = 1.0
) :
    Savable {
    override fun save() = saveToFile(saveFileName)

    companion object : Readable {
        override val saveFileName: String = "random_colors_transition_status.json"
        override fun loadFromFile(): HsvColorsTransitionSettings =
            loadFromFileOrSaveDefault(saveFileName, HsvColorsTransitionSettings())

        fun fromDto(hsvColorsTransitionSettingsDto: HsvColorsTransitionSettingsDto) = HsvColorsTransitionSettings(
            colorTransitionTime = hsvColorsTransitionSettingsDto.colorTransitionTime,
            hueStep = hsvColorsTransitionSettingsDto.hueStep,
            value = hsvColorsTransitionSettingsDto.value,
            saturation = hsvColorsTransitionSettingsDto.saturation,
        )
    }

}

@Serializable
class HsvColorsPulsingSettings private constructor(
    var colorPulseTime: Long = 3000,
    var hueStep: Double = 20.0,
    var saturation: Double = 1.0,
    var value: Double = 1.0,
) :
    Savable {
    override fun save() = saveToFile(saveFileName)

    companion object : Readable {
        override val saveFileName: String = "random_colors_pulsing_status.json"
        override fun loadFromFile(): HsvColorsPulsingSettings =
            loadFromFileOrSaveDefault(saveFileName, HsvColorsPulsingSettings())

        fun fromDto(hsvColorsPulsingSettingsDto: HsvColorsPulsingSettingsDto) = HsvColorsPulsingSettings(
            colorPulseTime = hsvColorsPulsingSettingsDto.colorPulseTime,
            value = hsvColorsPulsingSettingsDto.value,
            hueStep = hsvColorsPulsingSettingsDto.hueStep,
            saturation = hsvColorsPulsingSettingsDto.saturation,
        )
    }
}

@Serializable
class SelectedColorsTransitionSettings private constructor(
    var colorTransitionTime: Long = 3000,
    var colors: List<Color> = listOf(Color(0, 0, 0), Color(0, 0, 0))
) : Savable {
    override fun save() = saveToFile(saveFileName)

    companion object : Readable {
        override val saveFileName: String = "selected_colors_transition_status.json"
        override fun loadFromFile(): SelectedColorsTransitionSettings =
            loadFromFileOrSaveDefault(saveFileName, SelectedColorsTransitionSettings())

        fun fromDto(selectedColorsTransitionSettingsDto: SelectedColorsTransitionSettingsDto) =
            SelectedColorsTransitionSettings(
                colorTransitionTime = selectedColorsTransitionSettingsDto.colorTransitionTime,
                colors = selectedColorsTransitionSettingsDto.colors.map { it.toModel() })
    }

}

@Serializable
class SelectedColorsPulsingSettings private constructor(
    var colorPulseTime: Long = 3000,
    var colors: List<Color> = listOf(Color(0, 0, 0)),
) : Savable {
    override fun save() = saveToFile(saveFileName)

    companion object : Readable {
        override val saveFileName: String = "selected_colors_pulsing_status.json"
        override fun loadFromFile(): SelectedColorsPulsingSettings =
            loadFromFileOrSaveDefault(saveFileName, SelectedColorsPulsingSettings())

        fun fromDto(selectedColorsPulsingSettingsDto: SelectedColorsPulsingSettingsDto) = SelectedColorsPulsingSettings(
            colorPulseTime = selectedColorsPulsingSettingsDto.colorPulseTime,
            colors = selectedColorsPulsingSettingsDto.colors.map { it.toModel() }
        )
    }
}






