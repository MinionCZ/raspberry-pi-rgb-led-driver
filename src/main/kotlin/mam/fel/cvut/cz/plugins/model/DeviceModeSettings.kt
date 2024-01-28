package mam.fel.cvut.cz.plugins.model

import io.ktor.utils.io.core.use
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.Json.Default.decodeFromString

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
class SingleColorSettings private constructor(var color: Color = Color("", 0, 0, 0)) : Savable {
    override fun save() = saveToFile(saveFileName)

    companion object : Readable {
        override val saveFileName: String = "single_color_status.json"
        override fun loadFromFile(): SingleColorSettings = loadFromFileOrSaveDefault(saveFileName, SingleColorSettings())
    }
}

@Serializable
class RainbowSettings private constructor(var stepDelay: Int = 30) : Savable {
    override fun save() = saveToFile(saveFileName)

    companion object : Readable {
        override val saveFileName: String = "rainbow_status.json"
        override fun loadFromFile(): RainbowSettings = loadFromFileOrSaveDefault(fileName = saveFileName, RainbowSettings())
    }

}

@Serializable
class RandomColorsTransitionSettings private constructor(var colorTransitionTime: Int = 3000) : Savable {
    override fun save() = saveToFile(saveFileName)

    companion object : Readable {
        override val saveFileName: String = "random_colors_transition_status.json"
        override fun loadFromFile(): RandomColorsTransitionSettings =
            loadFromFileOrSaveDefault(saveFileName, RandomColorsTransitionSettings())
    }

}

@Serializable
class RandomColorsPulsingSettings private constructor(var colorPulseTime: Int = 3000) : Savable {
    override fun save() = saveToFile(saveFileName)

    companion object : Readable {
        override val saveFileName: String = "random_colors_pulsing_status.json"
        override fun loadFromFile(): RandomColorsPulsingSettings =
            loadFromFileOrSaveDefault(saveFileName, RandomColorsPulsingSettings())
    }
}

@Serializable
class SelectedColorsTransitionSettings private constructor(
    var colorTransitionTime: Int = 3000,
    var colors: List<Color> = emptyList()
) : Savable {
    override fun save() = saveToFile(saveFileName)

    companion object : Readable {
        override val saveFileName: String = "selected_colors_transition_status.json"
        override fun loadFromFile(): SelectedColorsTransitionSettings =
            loadFromFileOrSaveDefault(saveFileName, SelectedColorsTransitionSettings())
    }

}

@Serializable
class SelectedColorsPulsingSettings private constructor(
    var colorPulseTime: Int = 3000,
    var colors: List<Color> = emptyList()
) : Savable {
    override fun save() = saveToFile(saveFileName)

    companion object : Readable {
        override val saveFileName: String = "selected_colors_pulsing_status.json"
        override fun loadFromFile(): SelectedColorsPulsingSettings =
            loadFromFileOrSaveDefault(saveFileName, SelectedColorsPulsingSettings())
    }
}






