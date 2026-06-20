package es.tresdigits.questiona.back.feature.user

import es.tresdigits.questiona.back.common.BaseServiceImpl
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.Optional

/**
 * Implementación del servicio para la entidad UserEntity.
 */
@Service
class UserServiceImpl(
    repository: UserRepository,
    mapper: UserMapper,
    private val passwordEncoder: PasswordEncoder
) : BaseServiceImpl<UserEntity, UserDto, UserFilter, UserRepository>(repository, mapper), UserService {

    override fun findByEmail(email: String): Optional<UserEntity> = repository.findByEmail(email)

    @Transactional
    override fun create(dto: UserDto): UserDto {
        dto.password = dto.password?.let { passwordEncoder.encode(it) }
        return super.create(dto)
    }

    @Transactional
    override fun update(id: Long, dto: UserDto): UserDto {
        dto.password = dto.password?.let { passwordEncoder.encode(it) }
        return super.update(id, dto)
    }
}
