package es.tresdigits.questiona.back.feature.user

import es.tresdigits.questiona.back.common.BaseService
import java.util.Optional

/**
 * Interfaz de servicio para la entidad UserEntity.
 */
interface UserService : BaseService<UserDto, UserFilter> {
    fun findByEmail(email: String): Optional<UserEntity>
}
