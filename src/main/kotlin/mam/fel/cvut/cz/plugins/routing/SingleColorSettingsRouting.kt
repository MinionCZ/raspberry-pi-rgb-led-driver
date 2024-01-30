package mam.fel.cvut.cz.plugins.routing

import io.ktor.server.application.Application
import io.ktor.server.application.call
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.routing.route
import io.ktor.server.routing.routing
import mam.fel.cvut.cz.drivers.LedStripDriverManager
import mam.fel.cvut.cz.dto.SingleColorSettingsDto
import mam.fel.cvut.cz.model.DeviceMode
import mam.fel.cvut.cz.model.SingleColorSettings


fun Application.singleColorSettingsRouting() {
    routing {
        route("/single-color-settings") {
            getSingleColorSettings()
            postSingleColorSettings()
        }
    }
}


private fun Route.getSingleColorSettings() = get {
    call.respond(SingleColorSettingsDto.fromModel(SingleColorSettings.loadFromFile()))
}


private fun Route.postSingleColorSettings() = post {
    val newSingleColorSettings = SingleColorSettings.fromDto(call.receive<SingleColorSettingsDto>())
    newSingleColorSettings.save()
    LedStripDriverManager.instance.updateActualModeSettingsIfItIsSelected(DeviceMode.SINGLE_COLOR)
    call.respond(SingleColorSettingsDto.fromModel(SingleColorSettings.loadFromFile()))
}


