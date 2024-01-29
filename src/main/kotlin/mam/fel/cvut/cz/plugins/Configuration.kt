package mam.fel.cvut.cz.plugins


import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.application.*
import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.plugins.BadRequestException
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation
import io.ktor.server.plugins.requestvalidation.RequestValidation
import io.ktor.server.plugins.statuspages.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import mam.fel.cvut.cz.dto.ColorDto
import mam.fel.cvut.cz.exceptions.BaseServerException
import mam.fel.cvut.cz.model.Color

fun Application.configureSerialization() {
    install(ContentNegotiation) {
        json()
    }
}

fun Application.configureValidation() {
    install(RequestValidation) {
        validate<ColorDto> { it.validate() }
    }
}

fun Application.configureStatusPages() {
    install(StatusPages) {
        exception<BaseServerException> { call, cause ->
            call.respond(cause.status, message = cause)
        }
    }
}