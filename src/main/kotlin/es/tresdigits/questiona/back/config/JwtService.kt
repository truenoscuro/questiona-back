package es.tresdigits.questiona.back.config

import io.jsonwebtoken.Claims
import io.jsonwebtoken.Jwts
import io.jsonwebtoken.security.Keys
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service
import java.util.*
import javax.crypto.SecretKey

/**
 * Servicio para la gestión de tokens JWT.
 */
@Service
class JwtService(
    @Value("\${jwt.secret:6E5A7234753778214125442A472D4B6150645367566B59703373367639792442}")
    private val secretKey: String,
    @Value("\${jwt.expiration:86400000}")
    private val expiration: Long
) {

    private val key: SecretKey = Keys.hmacShaKeyFor(secretKey.toByteArray())

    fun generateToken(email: String, role: String): String = Jwts.builder()
        .subject(email)
        .claim("role", role)
        .issuedAt(Date())
        .expiration(Date(System.currentTimeMillis() + expiration))
        .signWith(key)
        .compact()

    fun getClaims(token: String): Claims = Jwts.parser()
        .verifyWith(key)
        .build()
        .parseSignedClaims(token)
        .payload

    fun getEmail(token: String): String = getClaims(token).subject

    fun getRole(token: String): String = getClaims(token).get("role", String::class.java)

    fun isTokenValid(token: String): Boolean = try {
        getClaims(token).expiration.after(Date())
    } catch (e: Exception) {
        false
    }
}
