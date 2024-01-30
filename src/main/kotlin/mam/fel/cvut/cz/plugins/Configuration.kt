package mam.fel.cvut.cz.plugins


import io.ktor.http.HttpStatusCode
import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.plugins.BadRequestException
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation
import io.ktor.server.plugins.requestvalidation.RequestValidation
import io.ktor.server.plugins.statuspages.*
import io.ktor.server.response.*
import mam.fel.cvut.cz.dto.ColorDto
import mam.fel.cvut.cz.dto.HsvColorsPulsingSettingsDto
import mam.fel.cvut.cz.dto.HsvColorsTransitionSettingsDto
import mam.fel.cvut.cz.dto.ProgramSettingsDto
import mam.fel.cvut.cz.dto.RainbowSettingsDto
import mam.fel.cvut.cz.dto.SelectedColorsPulsingSettingsDto
import mam.fel.cvut.cz.dto.SelectedColorsTransitionSettingsDto
import mam.fel.cvut.cz.dto.SingleColorSettingsDto
import mam.fel.cvut.cz.exceptions.BaseServerException
import mam.fel.cvut.cz.exceptions.toDto
import mam.fel.cvut.cz.plugins.routing.hsvPulsingColorSettingsRouter
import mam.fel.cvut.cz.plugins.routing.hsvTransitionSettingsRouting
import mam.fel.cvut.cz.plugins.routing.programSettingsRouting
import mam.fel.cvut.cz.plugins.routing.rainbowSettingsRouting
import mam.fel.cvut.cz.plugins.routing.selectedColorsTransitionSetting
import mam.fel.cvut.cz.plugins.routing.selectedPulsingColorsSettings
import mam.fel.cvut.cz.plugins.routing.singleColorSettingsRouting


fun Application.configureSerialization() {
    install(ContentNegotiation) {
        json()
    }
}

fun Application.configureValidation() {
    install(RequestValidation) {
        validate<ColorDto> { it.validate() }
        validate<ProgramSettingsDto> { it.validate() }
        validate<SingleColorSettingsDto> { it.validate() }
        validate<RainbowSettingsDto> { it.validate() }
        validate<HsvColorsTransitionSettingsDto> { it.validate() }
        validate<SelectedColorsTransitionSettingsDto> { it.validate() }
        validate<HsvColorsPulsingSettingsDto> { it.validate() }
        validate<SelectedColorsPulsingSettingsDto> { it.validate() }
    }
}

fun Application.configureStatusPages() {
    install(StatusPages) {
        exception<BaseServerException> { call, cause ->
            call.respond(cause.status, message = cause.toDto())
        }
        exception<BadRequestException> { call, badRequestException ->
            call.respond(
                HttpStatusCode.BadRequest,
                badRequestException.toDto()
            )
        }
    }
}


fun Application.configureRouting() {
    programSettingsRouting()
    singleColorSettingsRouting()
    rainbowSettingsRouting()
    hsvPulsingColorSettingsRouter()
    hsvTransitionSettingsRouting()
    selectedPulsingColorsSettings()
    selectedColorsTransitionSetting()
}