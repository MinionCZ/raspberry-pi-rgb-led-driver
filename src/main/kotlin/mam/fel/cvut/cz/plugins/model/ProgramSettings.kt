package mam.fel.cvut.cz.plugins.model

import kotlinx.serialization.Serializable


@Serializable
enum class DeviceMode {
    SINGLE_COLOR,
    RAINBOW,
    PULSING_RANDOM_COLORS,
    PULSING_SELECTED_COLORS,
    RANDOM_COLOR_TRANSITION,
    SELECTED_COLORS_TRANSITION,
    OFF,
}

@Serializable
class ProgramSettings private constructor(var activeMode: DeviceMode, var numberOfLeds: Int) : Savable {
    override fun save() = saveToFile(saveFileName)


    companion object : Readable {
        override val saveFileName: String = "program_settings.json"
        override fun loadFromFile(): ProgramSettings =
            loadFromFileOrSaveDefault(saveFileName, ProgramSettings(activeMode = DeviceMode.OFF, numberOfLeds = 0))
    }
}