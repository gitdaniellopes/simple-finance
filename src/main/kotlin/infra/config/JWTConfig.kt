package infra.config

import com.auth0.jwt.JWT
import com.auth0.jwt.JWTVerifier
import com.auth0.jwt.algorithms.Algorithm
import java.time.Instant

object JWTConfig {

    private const val SECRET = "0b4fa0ec-0474-4b81-938d-9b5f7110e7d3"
    private const val ISSUER = "dkacademy"
    private const val AUDIENCE = "dkacademy-auth"
    const val REALM = "Access to API"

    private val algorithm = Algorithm.HMAC512(SECRET)

    val verifier: JWTVerifier = JWT.require(algorithm)
        .withIssuer(ISSUER)
        .withAudience(AUDIENCE)
        .build()

    fun generatedToken(userId: String): String {
        return JWT.create()
            .withSubject(userId)
            .withIssuer(ISSUER)
            .withAudience(AUDIENCE)
            .withExpiresAt(Instant.now().plusSeconds(3600))
            .sign(algorithm)
    }
}