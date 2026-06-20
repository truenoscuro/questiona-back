package es.tresdigits.questiona.back.config

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.data.domain.AuditorAware
import org.springframework.data.jpa.repository.config.EnableJpaAuditing
import org.springframework.security.core.context.SecurityContextHolder
import java.util.*

/**
 * Configuración de la auditoría JPA para el sistema.
 * Habilita la captura automática de quién y cuándo se crean o modifican las entidades.
 */
@Configuration
@EnableJpaAuditing(auditorAwareRef = "auditorProvider")
class JpaAuditingConfig {

    /**
     * Define el proveedor del auditor actual.
     * Utiliza el usuario obtenido de Spring Security, si no existe usa "system".
     */
    @Bean
    fun auditorProvider(): AuditorAware<String> = AuditorAware {
        val authentication = SecurityContextHolder.getContext().authentication
        if (authentication == null || !authentication.isAuthenticated) {
            Optional.of("system")
        } else {
            Optional.of(authentication.name)
        }
    }
}
