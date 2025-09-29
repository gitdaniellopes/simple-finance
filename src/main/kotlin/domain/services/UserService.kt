package domain.services

import application.payloads.requests.LoginRequest
import application.payloads.responses.LoginResponse
import at.favre.lib.crypto.bcrypt.BCrypt
import domain.repository.UserRepository
import infra.config.JWTConfig

class UserService(
    private val userRepository: UserRepository
) {

    suspend fun login(loginRequest: LoginRequest): LoginResponse {

        val user = userRepository.findByEmail(loginRequest.email) ?: return LoginResponse(
            token = null,
            message = "Usuario nao encontrado"
        )

        val result = BCrypt.verifyer().verify(loginRequest.password.toCharArray(), user.passwordHash)

        if (!result.verified) {
            return LoginResponse(
                token = null,
                message = "Senha invalida"
            )
        }

        val token = JWTConfig.generatedToken(user.id)
        return LoginResponse(
            token = token,
            message = "Autenticado com sucesso"
        )
    }
}