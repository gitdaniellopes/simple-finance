package plugins

import application.routes.expenseRoutes
import application.routes.userRoutes
import domain.services.ExpenseService
import domain.services.UserService
import io.ktor.server.application.Application
import io.ktor.server.routing.routing
import org.koin.ktor.ext.inject

fun Application.configureRouting() {

    val expenseService by inject<ExpenseService>()
    val userService by inject<UserService>()

    routing {
        expenseRoutes(expenseService = expenseService)
        userRoutes(userService = userService)
    }
}
