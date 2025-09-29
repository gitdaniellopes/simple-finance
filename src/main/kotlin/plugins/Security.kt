package plugins

import infra.config.JWTConfig
import io.ktor.http.HttpStatusCode
import io.ktor.server.application.Application
import io.ktor.server.auth.authentication
import io.ktor.server.auth.jwt.JWTPrincipal
import io.ktor.server.auth.jwt.jwt
import io.ktor.server.response.respond

fun Application.configureSecurity() {

    authentication {
        jwt(name = "jwt-auth") {
            realm = JWTConfig.REALM
            verifier(JWTConfig.verifier)

            validate { credential ->
                val userId = credential.payload.subject
                if (userId != null) {
                    JWTPrincipal(credential.payload)
                } else null
            }

            challenge { bearer, realm ->
                call.respond(HttpStatusCode.Unauthorized, "Token invalido ou expirado: $bearer - $realm")
            }
        }
    }
}