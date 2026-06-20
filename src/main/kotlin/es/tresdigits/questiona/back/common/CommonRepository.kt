package es.tresdigits.questiona.back.common

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.JpaSpecificationExecutor
import org.springframework.data.repository.NoRepositoryBean

/**
 * Repositorio común que incluye soporte para JpaRepository y JpaSpecificationExecutor.
 */
@NoRepositoryBean
interface CommonRepository<E : BaseEntity> : JpaRepository<E, Long>, JpaSpecificationExecutor<E>
