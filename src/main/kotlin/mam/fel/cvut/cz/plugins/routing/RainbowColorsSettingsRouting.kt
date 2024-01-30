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
import mam.fel.cvut.cz.dto.RainbowSettingsDto
import mam.fel.cvut.cz.model.DeviceMode
import mam.fel.cvut.cz.model.RainbowSettings


fun Application.rainbowSettingsRouting() {
    routing {
        route("/rainbow-settings") {
            getRainbowSettings()
            postSingleColorSettings()
        }
    }
}


private fun Route.getRainbowSettings() = get {
    call.respond(RainbowSettingsDto.fromModel(RainbowSettings.loadFromFile()))
}


private fun Route.postSingleColorSettings() = post {
    val newRainbowSettings = RainbowSettings.fromDto(call.receive<RainbowSettingsDto>())
    newRainbowSettings.save()
    LedStripDriverManager.instance.updateActualModeSettingsIfItIsSelected(DeviceMode.RAINBOW)
    call.respond(RainbowSettingsDto.fromModel(RainbowSettings.loadFromFile()))
}
