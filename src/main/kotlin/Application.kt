package com.example

import io.ktor.server.application.*
import io.ktor.server.response.respondText
import io.ktor.server.routing.get
import io.ktor.server.routing.routing

fun main(args: Array<String>) {
    io.ktor.server.netty.EngineMain.main(args)
}

fun Application.module() {

    log.info("Starting Ktor server...")
    routing {
        get("/") {
            call.respondText("Hello finally server started!")
        }
    }
}
