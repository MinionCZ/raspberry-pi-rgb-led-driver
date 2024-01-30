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
import mam.fel.cvut.cz.dto.SelectedColorsTransitionSettingsDto
import mam.fel.cvut.cz.model.DeviceMode
import mam.fel.cvut.cz.model.SelectedColorsTransitionSettings

fun Application.selectedColorsTransitionSetting() {
    routing {
        route("/selected-colors-transition-settings") {
            getSelectedColorsTransitionSettings()
            postSelectedColorsTransitionSettings()
        }
    }
}


private fun Route.getSelectedColorsTransitionSettings() = get {
    call.respond(SelectedColorsTransitionSettingsDto.fromModel(SelectedColorsTransitionSettings.loadFromFile()))
}


private fun Route.postSelectedColorsTransitionSettings() = post {
    val newSelectedColorsTransitionSettings =
        SelectedColorsTransitionSettings.fromDto(call.receive<SelectedColorsTransitionSettingsDto>())
    newSelectedColorsTransitionSettings.save()
    LedStripDriverManager.instance.updateActualModeSettingsIfItIsSelected(DeviceMode.SELECTED_COLORS_TRANSITION)
    call.respond(SelectedColorsTransitionSettingsDto.fromModel(SelectedColorsTransitionSettings.loadFromFile()))
}



