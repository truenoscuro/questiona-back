package es.tresdigits.questiona.back.feature.user

import es.tresdigits.questiona.back.common.BaseEntity
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table

/**
 * Entidad que representa un usuario en el sistema.
 */
@Entity
@Table(name = "auth_user")
class UserEntity(
    @Column(nullable = false, unique = true)
    var email: String = "",

    @Column(nullable = false)
    var password: String = "",

    @ManyToOne
    @JoinColumn(name = "role_id", nullable = false)
    var role: RoleEntity? = null
) : BaseEntity()
