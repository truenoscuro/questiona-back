package es.tresdigits.questiona.back.feature.user

import es.tresdigits.questiona.back.common.BaseMapper
import org.springframework.stereotype.Component

/**
 * Mapper para convertir entre UserEntity y UserDto.
 */
@Component
class UserMapper : BaseMapper<UserEntity, UserDto> {

    override fun toDto(entity: UserEntity): UserDto = UserDto(
        email = entity.email,
        roleName = entity.role?.name,
        permissions = entity.role?.permissions?.map { it.name } ?: emptyList()
    ).apply {
        id = entity.id
        isActive = entity.isActive
        createdAt = entity.createdAt
        createdBy = entity.createdBy
        updatedAt = entity.updatedAt
        updatedBy = entity.updatedBy
    }

    override fun toEntity(dto: UserDto): UserEntity = UserEntity(
        email = dto.email,
        password = dto.password ?: ""
    ).apply {
        id = dto.id
        isActive = dto.isActive
    }
}
