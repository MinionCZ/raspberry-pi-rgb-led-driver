package mam.fel.cvut.cz

import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import mam.fel.cvut.cz.plugins.*
import mam.fel.cvut.cz.plugins.configuration.configureSerialization

fun main() {
    embeddedServer(Netty, port = 8080, host = "0.0.0.0", module = Application::module).start(wait = true)
}

fun Application.module() {
    configureRouting()
    configureSerialization()
}
