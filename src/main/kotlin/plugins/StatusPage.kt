package plugins

import application.payloads.responses.ErrorResponse
import io.ktor.http.HttpStatusCode
import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.application.log
import io.ktor.server.plugins.BadRequestException
import io.ktor.server.plugins.requestvalidation.RequestValidationException
import io.ktor.server.plugins.statuspages.StatusPages
import io.ktor.server.response.respond
import io.ktor.server.response.respondText

fun Application.configureStatusPage() {
    install(StatusPages) {
        exception<Throwable> { call, cause ->
            call.respondText(text = "500: $cause", status = HttpStatusCode.InternalServerError)
        }

        exception<RequestValidationException> { call, cause ->
            call.respond(
                status = HttpStatusCode.BadRequest,
                message = mapOf("erros" to cause.reasons),
            )
        }

        //hexString has 24 characters
        exception<IllegalArgumentException> { call, cause ->
            call.application.log.error("500", cause.cause)
            if (cause.message?.contains("hexString has 24 characters") == true) {
                call.respond(
                    HttpStatusCode.BadRequest,
                    ErrorResponse(400, cause.message.toString())
                )
            } else {
                call.respond(
                    HttpStatusCode.BadRequest,
                    ErrorResponse(400, cause.message.toString())
                )
            }
        }

        exception<BadRequestException> { call, cause ->
            call.respond(HttpStatusCode.BadRequest, mapOf("error" to "O id informado <UNK> invalido."))
        }

        status(HttpStatusCode.NotFound) { call, status ->
            call.respond(status, ErrorResponse(
                status = status.value,
                message = status.description
            ))
        }
    }
}
