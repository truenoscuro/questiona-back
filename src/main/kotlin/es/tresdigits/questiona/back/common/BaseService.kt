package es.tresdigits.questiona.back.common

/**
 * Interfaz base para los servicios del sistema.
 */
interface BaseService<D : BaseDto, F : BaseFilter> {

    /**
     * Crea un nuevo registro.
     */
    fun create(dto: D): D

    /**
     * Edita un registro existente.
     */
    fun update(id: Long, dto: D): D

    /**
     * Elimina un registro por su ID (borrado lógico o físico según implementación).
     */
    fun delete(id: Long)

    /**
     * Obtiene un registro por su ID.
     */
    fun getById(id: Long): D

    /**
     * Obtiene una lista paginada utilizando filtros.
     */
    fun getPage(filter: F): BasePageResponse<D>
}
