package application.payloads.responses

import kotlinx.serialization.Serializable

@Serializable
data class SimpleResponse(
    val isSuccess: Boolean,
    val message: String
)
