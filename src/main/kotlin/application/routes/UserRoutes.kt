package application.routes

import application.payloads.requests.LoginRequest
import domain.services.UserService
import io.ktor.http.HttpStatusCode
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.post
import io.ktor.server.routing.route

fun Route.userRoutes(userService: UserService) {
    route("/user") {
        login(userService)
    }
}

private fun Route.login(userService: UserService) {
    post("/login") {
        val loginRequest = call.receive<LoginRequest>()
        val loginResponse = userService.login(loginRequest)
        if (loginResponse.token != null) {
            call.respond(HttpStatusCode.OK, loginResponse)
        } else {
            call.respond(HttpStatusCode.BadRequest, loginResponse)
        }
    }
}