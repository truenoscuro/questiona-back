package es.tresdigits.questiona.back.auth

import es.tresdigits.questiona.back.config.JwtService
import es.tresdigits.questiona.back.user.UserService
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.stereotype.Service

/**
 * Implementación del servicio para la autenticación.
 */
@Service
class AuthServiceImpl(
    private val authenticationManager: AuthenticationManager,
    private val userService: UserService,
    private val jwtService: JwtService
) : AuthService {

    override fun login(loginDto: LoginDto): AuthResponseDto {
        authenticationManager.authenticate(
            UsernamePasswordAuthenticationToken(loginDto.email, loginDto.password)
        )
        val user = userService.findByEmail(loginDto.email).orElseThrow { RuntimeException("User not found") }
        val token = jwtService.generateToken(user.email, user.role?.name ?: "USER")
        return AuthResponseDto(token)
    }
}
