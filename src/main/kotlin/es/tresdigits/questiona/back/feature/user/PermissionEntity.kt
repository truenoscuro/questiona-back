package es.tresdigits.questiona.back.feature.user

import es.tresdigits.questiona.back.common.BaseEntity
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Table

/**
 * Entidad que representa un permiso en el sistema.
 */
@Entity
@Table(name = "auth_permission")
class PermissionEntity(
    @Column(nullable = false, unique = true)
    var name: String = ""
) : BaseEntity()
