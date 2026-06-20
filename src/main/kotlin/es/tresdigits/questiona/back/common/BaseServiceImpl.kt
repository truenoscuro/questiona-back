package es.tresdigits.questiona.back.common

import org.springframework.data.jpa.domain.Specification
import org.springframework.transaction.annotation.Transactional
import jakarta.persistence.criteria.Predicate

/**
 * Implementación base de la lógica de servicio común.
 */
abstract class BaseServiceImpl<E : BaseEntity, D : BaseDto, F : BaseFilter, R : CommonRepository<E>>(
    protected val repository: R,
    protected val mapper: BaseMapper<E, D>
) : BaseService<D, F> {

    @Transactional
    override fun create(dto: D): D {
        val entity = mapper.toEntity(dto)
        return mapper.toDto(repository.save(entity))
    }

    @Transactional
    override fun update(id: Long, dto: D): D {
        if (!repository.existsById(id)) {
            throw RuntimeException("Entity not found with id: $id")
        }
        dto.id = id
        val entity = mapper.toEntity(dto)
        return mapper.toDto(repository.save(entity))
    }

    @Transactional
    override fun delete(id: Long) {
        val entity = repository.findById(id).orElseThrow { RuntimeException("Entity not found with id: $id") }
        entity.isActive = false
        repository.save(entity)
    }

    @Transactional(readOnly = true)
    override fun getById(id: Long): D {
        val entity = repository.findById(id).orElseThrow { RuntimeException("Entity not found with id: $id") }
        return mapper.toDto(entity)
    }

    @Transactional(readOnly = true)
    override fun getPage(filter: F): BasePageResponse<D> {
        val specification = getSpecification(filter)
        val pageable = filter.toPageable()
        val page = repository.findAll(specification, pageable)
        return BasePageResponse(
            content = mapper.toDto(page.content),
            totalElements = page.totalElements,
            totalPages = page.totalPages,
            size = page.size,
            number = page.number,
            numberOfElements = page.numberOfElements,
            first = page.isFirst,
            last = page.isLast,
            empty = page.isEmpty
        )
    }

    /**
     * Genera una especificación genérica basada en los filtros proporcionados.
     */
    open fun getSpecification(filter: F): Specification<E> = Specification { root, _, cb ->
        val predicates = mutableListOf<Predicate>()
        filter.filters.forEach { (key, value) ->
            value?.let {
                if (it is String) {
                    predicates.add(cb.like(cb.lower(root.get(key)), "%${it.lowercase()}%"))
                } else {
                    predicates.add(cb.equal(root.get<Any>(key), it))
                }
            }
        }
        cb.and(*predicates.toTypedArray())
    }
}
