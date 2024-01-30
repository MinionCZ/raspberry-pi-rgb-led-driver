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
import mam.fel.cvut.cz.dto.HsvColorsTransitionSettingsDto
import mam.fel.cvut.cz.model.DeviceMode
import mam.fel.cvut.cz.model.HsvColorsTransitionSettings

fun Application.hsvTransitionSettingsRouting() {
    routing {
        route("/hsv-transition-settings") {
            getHsvTransitionSettings()
            postHsvTransitionSettings()
        }
    }
}

private fun Route.getHsvTransitionSettings() = get {
    call.respond(HsvColorsTransitionSettingsDto.fromModel(HsvColorsTransitionSettings.loadFromFile()))
}


private fun Route.postHsvTransitionSettings() = post {
    val newHsvColorsTransitionSettings =
        HsvColorsTransitionSettings.fromDto(call.receive<HsvColorsTransitionSettingsDto>())
    newHsvColorsTransitionSettings.save()
    LedStripDriverManager.instance.updateActualModeSettingsIfItIsSelected(DeviceMode.HSV_COLOR_TRANSITION)
    call.respond(HsvColorsTransitionSettingsDto.fromModel(HsvColorsTransitionSettings.loadFromFile()))
}
