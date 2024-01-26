package mam.fel.cvut.cz

import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import mam.fel.cvut.cz.plugins.*
import mam.fel.cvut.cz.plugins.configuration.configureSerialization
import mam.fel.cvut.cz.plugins.database.configDatabase

fun main(args: Array<String>) {
    embeddedServer(
        Netty, commandLineEnvironment(args)
    ).start(wait = true)
}

fun Application.module() {
    configureRouting()
    configureSerialization()
    configDatabase(environment.config)
}
