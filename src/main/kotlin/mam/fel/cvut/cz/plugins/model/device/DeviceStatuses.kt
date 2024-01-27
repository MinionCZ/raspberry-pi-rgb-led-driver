package mam.fel.cvut.cz.plugins.model.device

import io.ktor.utils.io.core.use
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.Json.Default.decodeFromString
import mam.fel.cvut.cz.plugins.model.Color

private const val SAVING_DIRECTORY = "./system_saves"


enum class DeviceMode {
    SINGLE_COLOR,
    RAINBOW,
    PULSING_RANDOM_COLORS,
    PULSING_SELECTED_COLORS,
    RANDOM_COLOR_TRANSITION,
    SELECTED_COLORS_TRANSITION,
}

fun interface Savable {
    fun save()
}

interface Readable {
    val saveFileName: String
    fun loadFromFile(): Savable
}

private inline fun <reified T : Savable> loadFromFileOrSaveDefault(fileName: String, default: T): T {
    val path = "$SAVING_DIRECTORY/$fileName"
    val file = File(path)
    if (!file.exists()) {
        default.save()
        return default
    }
    FileInputStream(file).use {
        return decodeFromString(it.readBytes().contentToString())
    }
}

private fun Savable.saveToFile(saveFileName: String) {
    val serializedObject = Json.encodeToString(this)
    createSavingDirectoryIfItDoesNotExists()
    FileOutputStream("$SAVING_DIRECTORY/$saveFileName").use {
        it.write(serializedObject.toByteArray())
    }
}

private fun createSavingDirectoryIfItDoesNotExists() {
    val savingDirectory = File(SAVING_DIRECTORY)
    if (savingDirectory.exists()) {
        return
    }
    savingDirectory.mkdirs()
}


@Serializable
class SingleColorStatus private constructor(var color: Color = Color("", 0, 0, 0)) : Savable {
    override fun save() = saveToFile(saveFileName)

    companion object : Readable {
        override val saveFileName: String = "single_color_status.json"
        override fun loadFromFile(): SingleColorStatus = loadFromFileOrSaveDefault(saveFileName, SingleColorStatus())
    }
}

@Serializable
class RainbowStatus private constructor(var stepDelay: Int = 30) : Savable {
    override fun save() = saveToFile(saveFileName)

    companion object : Readable {
        override val saveFileName: String = "rainbow_status.json"
        override fun loadFromFile(): RainbowStatus = loadFromFileOrSaveDefault(fileName = saveFileName, RainbowStatus())
    }

}

@Serializable
class RandomColorsTransitionStatus private constructor(var colorTransitionTime: Int = 3000) : Savable {
    override fun save() = saveToFile(saveFileName)

    companion object : Readable {
        override val saveFileName: String = "random_colors_transition_status.json"
        override fun loadFromFile(): RandomColorsTransitionStatus =
            loadFromFileOrSaveDefault(saveFileName, RandomColorsTransitionStatus())
    }

}

@Serializable
class RandomColorsPulsingStatus private constructor(var colorPulseTime: Int = 3000) : Savable {
    override fun save() = saveToFile(saveFileName)

    companion object : Readable {
        override val saveFileName: String = "random_colors_pulsing_status.json"
        override fun loadFromFile(): RandomColorsPulsingStatus =
            loadFromFileOrSaveDefault(saveFileName, RandomColorsPulsingStatus())
    }
}

@Serializable
class SelectedColorsTransitionStatus private constructor(
    var colorTransitionTime: Int = 3000,
    var colors: List<Color> = emptyList()
) : Savable {
    override fun save() = saveToFile(saveFileName)

    companion object : Readable {
        override val saveFileName: String = "selected_colors_transition_status.json"
        override fun loadFromFile(): SelectedColorsTransitionStatus =
            loadFromFileOrSaveDefault(saveFileName, SelectedColorsTransitionStatus())
    }

}

@Serializable
class SelectedColorsPulsingStatus private constructor(
    var colorPulseTime: Int = 3000,
    var colors: List<Color> = emptyList()
) : Savable {
    override fun save() = saveToFile(saveFileName)

    companion object : Readable {
        override val saveFileName: String = "selected_colors_pulsing_status.json"
        override fun loadFromFile(): SelectedColorsPulsingStatus =
            loadFromFileOrSaveDefault(saveFileName, SelectedColorsPulsingStatus())
    }
}






