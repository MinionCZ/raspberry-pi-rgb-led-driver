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
import mam.fel.cvut.cz.dto.SelectedColorsPulsingSettingsDto
import mam.fel.cvut.cz.model.DeviceMode
import mam.fel.cvut.cz.model.SelectedColorsPulsingSettings

fun Application.selectedPulsingColorsSettings() {
    routing {
        route("/selected-pulsing-colors-settings") {
            getSelectedPulsingColorsSettings()
            postSelectedPulsingColorsSettings()
        }
    }
}


private fun Route.getSelectedPulsingColorsSettings() = get {
    call.respond(SelectedColorsPulsingSettingsDto.fromModel(SelectedColorsPulsingSettings.loadFromFile()))
}


private fun Route.postSelectedPulsingColorsSettings() = post {
    val newSelectedPulsingColorsSettings =
        SelectedColorsPulsingSettings.fromDto(call.receive<SelectedColorsPulsingSettingsDto>())
    newSelectedPulsingColorsSettings.save()
    LedStripDriverManager.instance.updateActualModeSettingsIfItIsSelected(DeviceMode.PULSING_SELECTED_COLORS)
    call.respond(SelectedColorsPulsingSettingsDto.fromModel(SelectedColorsPulsingSettings.loadFromFile()))
}
