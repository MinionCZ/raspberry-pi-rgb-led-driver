package mam.fel.cvut.cz

import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import mam.fel.cvut.cz.drivers.LedStripDriverManager
import mam.fel.cvut.cz.plugins.*
import mam.fel.cvut.cz.plugins.configureSerialization
import mam.fel.cvut.cz.plugins.routing.programSettingsRouting
import mam.fel.cvut.cz.plugins.routing.singleColorSettingsRouting

fun main(args: Array<String>) {
    embeddedServer(
        Netty, commandLineEnvironment(args)
    ).start(wait = true)
}

fun Application.module() {
    configureRouting()
    configureSerialization()
    configureValidation()
    configureStatusPages()
//    LedStripDriverManager.init(environment)
}
