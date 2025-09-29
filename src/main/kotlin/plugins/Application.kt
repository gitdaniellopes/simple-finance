package plugins

import at.favre.lib.crypto.bcrypt.BCrypt
import com.br.plugins.configureFrameworks
import com.br.plugins.configureMonitoring
import com.br.plugins.configureSerialization
import domain.entities.UserEntity
import domain.repository.UserRepository
import io.ktor.server.application.Application
import io.ktor.server.engine.embeddedServer
import io.ktor.server.netty.Netty
import kotlinx.coroutines.launch
import org.koin.ktor.ext.inject

fun main() {
    embeddedServer(Netty, port = 8080, host = "0.0.0.0") {

        val userRepository by inject<UserRepository>()

        configureFrameworks()
        configureSerialization()
        configureRequestValidation()
        configureSecurity()
        configureStatusPage()
        configureMonitoring()
        configureRouting()

        launch {
            val email = "teste@gmail.com"
            val userExists = userRepository.findByEmail(email) != null
            if (!userExists) {
                val passwordHash = BCrypt.withDefaults().hashToString(12, "123456".toCharArray())
                val userEntity = UserEntity(
                    email = email,
                    passwordHash = passwordHash
                )
                userRepository.create(userEntity)
            }
        }
    }.start(wait = true)
}

