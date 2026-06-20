package es.tresdigits.questiona.back.auth

/**
 * Interfaz de servicio para la autenticación.
 */
interface AuthService {
    fun login(loginDto: LoginDto): AuthResponseDto
}
