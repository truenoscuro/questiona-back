package es.tresdigits.questiona.back.common

/**
 * Clase genérica para devolver resultados paginados.
 * Reemplaza el uso de org.springframework.data.domain.Page en la API.
 */
data class BasePageResponse<D>(
    val content: List<D>,
    val totalElements: Long,
    val totalPages: Int,
    val size: Int,
    val number: Int,
    val numberOfElements: Int,
    val first: Boolean,
    val last: Boolean,
    val empty: Boolean
)
