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
import mam.fel.cvut.cz.dto.HsvColorsPulsingSettingsDto
import mam.fel.cvut.cz.model.DeviceMode
import mam.fel.cvut.cz.model.HsvColorsPulsingSettings


fun Application.hsvPulsingColorSettingsRouter() {
    routing {
        route("/hsv-pulsing-settings") {
            getHsvPulsingSettings()
            postHsvPulsingSettings()
        }
    }
}

private fun Route.getHsvPulsingSettings() = get {
    call.respond(HsvColorsPulsingSettingsDto.fromModel(HsvColorsPulsingSettings.loadFromFile()))
}


private fun Route.postHsvPulsingSettings() = post {
    val newHsvColorsPulsingSettings =
        HsvColorsPulsingSettings.fromDto(call.receive<HsvColorsPulsingSettingsDto>())
    newHsvColorsPulsingSettings.save()
    LedStripDriverManager.instance.updateActualModeSettingsIfItIsSelected(DeviceMode.PULSING_HSV_COLORS)
    call.respond(HsvColorsPulsingSettingsDto.fromModel(HsvColorsPulsingSettings.loadFromFile()))
}

