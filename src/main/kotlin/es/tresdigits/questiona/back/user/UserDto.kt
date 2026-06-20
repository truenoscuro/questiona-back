package es.tresdigits.questiona.back.user

import es.tresdigits.questiona.back.common.BaseDto

/**
 * DTO para la entidad UserEntity.
 */
class UserDto(
    var email: String = "",
    var password: String? = null,
    var roleName: String? = null,
    var permissions: List<String> = emptyList()
) : BaseDto()
