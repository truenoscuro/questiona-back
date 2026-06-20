package es.tresdigits.questiona.back.common

import org.springframework.data.domain.PageRequest
import org.springframework.data.domain.Pageable
import org.springframework.data.domain.Sort

/**
 * Clase base para filtros de búsqueda paginada.
 */
open class BaseFilter(
    var page: Int = 0,
    var size: Int = 10,
    var sortField: String = "id",
    var sortDirection: String = "ASC",
    var filters: Map<String, Any?> = mutableMapOf()
) {
    /**
     * Retorna un objeto Pageable basado en los parámetros del filtro.
     */
    fun toPageable(): Pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.fromString(sortDirection), sortField))
}
