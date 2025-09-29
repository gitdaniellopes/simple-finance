package application.validations

import application.payloads.requests.CreateUpdateExpenseRequest
import io.ktor.server.plugins.requestvalidation.RequestValidationConfig
import io.ktor.server.plugins.requestvalidation.ValidationResult

fun RequestValidationConfig.expenseValidations() {
    validate<CreateUpdateExpenseRequest> { request ->
        when {
            request.title.isBlank() -> ValidationResult.Invalid("O titulo não pode ser nulo")
            request.amount <= 0 -> ValidationResult.Invalid("O valor precisa ser maior que 0")
            else -> ValidationResult.Valid
        }
    }
}