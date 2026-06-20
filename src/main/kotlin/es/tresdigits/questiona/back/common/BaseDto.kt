package es.tresdigits.questiona.back.common

import java.time.LocalDateTime

/**
 * DTO base con las propiedades comunes a todas las entidades.
 */
abstract class BaseDto(
    var id: Long? = null,
    var isActive: Boolean = true,
    var createdAt: LocalDateTime? = null,
    var createdBy: String? = null,
    var updatedAt: LocalDateTime? = null,
    var updatedBy: String? = null
)
