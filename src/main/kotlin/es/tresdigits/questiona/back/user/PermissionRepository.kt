package es.tresdigits.questiona.back.user

import es.tresdigits.questiona.back.common.CommonRepository
import org.springframework.stereotype.Repository

/**
 * Repositorio para la entidad PermissionEntity.
 */
@Repository
interface PermissionRepository : CommonRepository<PermissionEntity>
