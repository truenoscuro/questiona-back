package es.tresdigits.questiona.back.common

import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.web.bind.annotation.*

/**
 * Controlador base con las funciones comunes.
 */
abstract class BaseController<D : BaseDto, F : BaseFilter>(
    protected val service: BaseService<D, F>
) {

    /**
     * Nombre base del recurso para permisos (ej: USER, FEATURE).
     * Se obtiene del nombre de la clase eliminando 'Controller'.
     */
    protected val resourceName: String = this::class.simpleName?.replace("Controller", "")?.uppercase() ?: "UNKNOWN"

    @ModelAttribute
    fun read(): String = "${resourceName}_READ"

    @ModelAttribute
    fun allowDelete(): String = "${resourceName}_ALLOW_DELETE"

    @ModelAttribute
    fun collaborator(): String = "${resourceName}_COLLABORATOR"

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority(read)")
    fun getById(
        @ModelAttribute read: String, @PathVariable id: Long
    ): D = service.getById(id)

    @GetMapping
    @PreAuthorize("hasAuthority(read)")
    fun getPage(
        @ModelAttribute read: String, @ModelAttribute filter: F
    ): BasePageResponse<D> = service.getPage(filter)

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority(allowDelete)")
    fun delete(
        @ModelAttribute allowDelete: String, @PathVariable id: Long
    ) = service.delete(id)

    @PostMapping
    @PreAuthorize("hasAuthority(collaborator)")
    fun create(
        @ModelAttribute collaborator: String, @RequestBody dto: D
    ): D = service.create(dto)

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority(collaborator)")
    fun update(
        @ModelAttribute collaborator: String, @PathVariable id: Long, @RequestBody dto: D
    ): D = service.update(id, dto)
}
