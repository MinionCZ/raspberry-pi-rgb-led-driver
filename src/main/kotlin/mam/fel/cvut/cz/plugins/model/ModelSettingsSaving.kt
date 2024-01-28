package mam.fel.cvut.cz.plugins.model

import io.ktor.utils.io.core.use
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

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



internal inline fun <reified T : Savable> loadFromFileOrSaveDefault(fileName: String, default: T): T {
    val path = "$SAVING_DIRECTORY/$fileName"
    val file = File(path)
    if (!file.exists()) {
        default.save()
        return default
    }
    FileInputStream(file).use {
        return Json.decodeFromString(it.readBytes().contentToString())
    }
}

internal fun Savable.saveToFile(saveFileName: String) {
    val serializedObject = Json.encodeToString(this)
    createSavingDirectoryIfItDoesNotExists()
    FileOutputStream("$SAVING_DIRECTORY/$saveFileName").use {
        it.write(serializedObject.toByteArray())
    }
}

internal fun createSavingDirectoryIfItDoesNotExists() {
    val savingDirectory = File(SAVING_DIRECTORY)
    if (savingDirectory.exists()) {
        return
    }
    savingDirectory.mkdirs()
}