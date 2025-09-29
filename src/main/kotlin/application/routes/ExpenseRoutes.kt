package application.routes

import application.payloads.requests.CreateUpdateExpenseRequest
import domain.services.ExpenseService
import io.ktor.http.HttpStatusCode
import io.ktor.server.auth.authenticate
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.delete
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.routing.put
import io.ktor.server.routing.route

fun Route.expenseRoutes(
    expenseService: ExpenseService
) {
    route(path = "/expense") {
        authenticate("jwt-auth") {
            findAll(expenseService)
            findById(expenseService)
            create(expenseService)
            update(expenseService)
            remove(expenseService)
        }
    }
}

private fun Route.findAll(expenseService: ExpenseService) {

    get {
        val expenses = expenseService.findAll()
        call.respond(HttpStatusCode.OK, expenses)
    }
}

private fun Route.findById(expenseService: ExpenseService) {

    get("/{id}") {
        call.parameters["id"]?.let { id ->
            expenseService.findById(id)?.let { expenseResponse ->
                call.respond(HttpStatusCode.OK, expenseResponse)
            }
        } ?: call.respond(HttpStatusCode.NotFound, "Id mal formatado ou ausente")
    }
}

private fun Route.create(expenseService: ExpenseService) {
    post {
        val request = call.receive<CreateUpdateExpenseRequest>()
        val simpleResponse = expenseService.create(request)
        if (simpleResponse.isSuccess) {
            call.respond(HttpStatusCode.Created, simpleResponse)
        } else {
            call.respond(HttpStatusCode.BadRequest, simpleResponse)
        }
    }
}

private fun Route.update(expenseService: ExpenseService) {
    put("/{id}") {
        val id =
            call.parameters["id"] ?: return@put call.respond(HttpStatusCode.BadRequest, "Id mal formatado ou ausente")
        val request = call.receive<CreateUpdateExpenseRequest>()
        val simpleResponse = expenseService.update(id, request)
        if (simpleResponse.isSuccess) {
            call.respond(HttpStatusCode.OK, simpleResponse)
        } else {
            call.respond(HttpStatusCode.BadRequest, simpleResponse)
        }
    }
}

private fun Route.remove(expenseService: ExpenseService) {
    delete("/{id}") {
        call.parameters["id"]?.let { id ->
            val simpleResponse = expenseService.delete(id)
            if (simpleResponse.isSuccess) {
                call.respond(HttpStatusCode.OK, simpleResponse)
            } else {
                call.respond(HttpStatusCode.BadRequest, simpleResponse)
            }
        } ?: call.respond(HttpStatusCode.BadRequest, "Id mal formatado ou ausente")
    }
}