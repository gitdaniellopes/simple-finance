package application.mappers

import application.payloads.requests.CreateUpdateExpenseRequest
import application.payloads.responses.ExpenseResponse
import domain.entities.ExpenseEntity
import util.toBrazilianFormat
import java.time.LocalDateTime

fun CreateUpdateExpenseRequest.toUpdateEntity(entity: ExpenseEntity): ExpenseEntity {
    return entity.copy(
        title = this.title,
        amount = this.amount,
        categoryId = this.categoryId
    )
}

fun CreateUpdateExpenseRequest.toExpenseEntity(): ExpenseEntity {
    return ExpenseEntity(
        title = title,
        amount = amount,
        createdAt = LocalDateTime.now(),
        categoryId = categoryId
    )
}

fun ExpenseEntity.toExpenseResponse(): ExpenseResponse {
    return ExpenseResponse(
        id = this.id,
        title = this.title,
        amount = this.amount,
        categoryId = this.categoryId,
        createdAt = this.createdAt.toBrazilianFormat(),
    )
}