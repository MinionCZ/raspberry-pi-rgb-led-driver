package mam.fel.cvut.cz.plugins.routing

import io.ktor.server.application.*
import io.ktor.server.request.receive
import io.ktor.server.response.*
import io.ktor.server.routing.*
import mam.fel.cvut.cz.drivers.LedStripDriverManager
import mam.fel.cvut.cz.dto.ProgramSettingsDto
import mam.fel.cvut.cz.model.ProgramSettings

fun Application.programSettingsRouting() {
    routing {
        route("/program-settings") {
            getProgramSettings()
            postProgramSettings()
        }
    }

}

private fun Route.getProgramSettings() = get {
    call.respond(ProgramSettingsDto.fromModel(ProgramSettings.loadFromFile()))
}


private fun Route.postProgramSettings() = post {
    val newProgramSettings = ProgramSettings.fromDto(call.receive<ProgramSettingsDto>())
    newProgramSettings.save()
    LedStripDriverManager.instance.updateSettings(newProgramSettings)
    call.respond(ProgramSettingsDto.fromModel(ProgramSettings.loadFromFile()))
}