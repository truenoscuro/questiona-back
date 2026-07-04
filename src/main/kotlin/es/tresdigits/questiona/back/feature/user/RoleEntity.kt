package es.tresdigits.questiona.back.feature.user

import es.tresdigits.questiona.back.common.BaseEntity
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.JoinTable
import jakarta.persistence.ManyToMany
import jakarta.persistence.Table
import jakarta.persistence.JoinColumn

/**
 * Entidad que representa un rol en el sistema.
 */
@Entity
@Table(name = "auth_role")
class RoleEntity(
    @Column(nullable = false, unique = true)
    var name: String = "",

    @ManyToMany
    @JoinTable(
        name = "auth_role_permissions",
        joinColumns = [JoinColumn(name = "role_id")],
        inverseJoinColumns = [JoinColumn(name = "permission_id")]
    )
    var permissions: MutableSet<PermissionEntity> = mutableSetOf()
) : BaseEntity()
