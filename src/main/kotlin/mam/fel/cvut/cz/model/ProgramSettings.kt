package mam.fel.cvut.cz.model

import kotlinx.serialization.Serializable
import mam.fel.cvut.cz.dto.ProgramSettingsDto


@Serializable
enum class DeviceMode {
    SINGLE_COLOR,
    RAINBOW,
    PULSING_HSV_COLORS,
    PULSING_SELECTED_COLORS,
    HSV_COLOR_TRANSITION,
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

        fun fromDto(programSettingsDto: ProgramSettingsDto) =
            ProgramSettings(programSettingsDto.activeMode, programSettingsDto.numberOfLeds)
    }
}