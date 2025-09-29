package application.payloads.responses

import kotlinx.serialization.Serializable

@Serializable
data class ExpenseResponse(
    val id: String,
    val title: String,
    val amount: Double,
    val createdAt: String,
    val categoryId: String,
)
