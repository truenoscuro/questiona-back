package es.tresdigits.questiona.back.config

import es.tresdigits.questiona.back.user.UserService
import org.springframework.security.core.authority.SimpleGrantedAuthority
import org.springframework.security.core.userdetails.User
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.security.core.userdetails.UsernameNotFoundException
import org.springframework.stereotype.Service

/**
 * Implementación de UserDetailsService para Spring Security.
 */
@Service
class UserDetailsServiceImpl(
    private val userService: UserService
) : UserDetailsService {

    override fun loadUserByUsername(username: String): UserDetails {
        val user = userService.findByEmail(username)
            .orElseThrow { UsernameNotFoundException("User not found with email: $username") }

        val authorities = user.role?.permissions?.map { SimpleGrantedAuthority(it.name) } ?: emptyList()

        return User(user.email, user.password, authorities)
    }
}
