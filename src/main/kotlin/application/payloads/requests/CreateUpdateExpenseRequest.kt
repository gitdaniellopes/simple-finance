package application.payloads.requests

import kotlinx.serialization.Serializable

@Serializable
data class CreateUpdateExpenseRequest(
    val title: String,
    val amount: Double,
    val categoryId: String
)
