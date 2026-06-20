package es.tresdigits.questiona.back.feature.user

import es.tresdigits.questiona.back.common.CommonRepository
import org.springframework.stereotype.Repository
import java.util.Optional

/**
 * Repositorio para la entidad UserEntity.
 */
@Repository
interface UserRepository : CommonRepository<UserEntity> {
    fun findByEmail(email: String): Optional<UserEntity>
}
