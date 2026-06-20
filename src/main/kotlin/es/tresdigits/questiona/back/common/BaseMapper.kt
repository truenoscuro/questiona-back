package es.tresdigits.questiona.back.common

/**
 * Interfaz base para los mappers del sistema.
 * @param E Tipo de la Entidad
 * @param D Tipo del DTO
 */
interface BaseMapper<E : BaseEntity, D : BaseDto> {

    /**
     * Convierte una entidad a DTO.
     */
    fun toDto(entity: E): D

    /**
     * Convierte un DTO a entidad.
     */
    fun toEntity(dto: D): E

    /**
     * Convierte una lista de entidades a una lista de DTOs.
     */
    fun toDto(entities: List<E>): List<D> = entities.map { toDto(it) }
}
