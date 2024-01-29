package mam.fel.cvut.cz.model

import io.ktor.utils.io.core.use
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

private const val SAVING_DIRECTORY = "./system_saves"


@Serializable
sealed interface Savable {
    fun save()
}

@Serializable
sealed interface Readable {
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
    FileInputStream(file).use { fis ->
        return Json.decodeFromString(fis.readBytes().map { it.toInt().toChar() }.joinToString(separator = ""))
    }
}

internal inline fun <reified T: Savable> T.saveToFile(saveFileName: String) {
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