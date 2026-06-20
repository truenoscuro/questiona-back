---
name: Feature Generator
description: Guía para la creación de nuevas funcionalidades siguiendo el patrón Kotlin MVC.
---
# Skill: Kotlin MVC Feature Generator

Esta skill ayuda a generar una nueva funcionalidad (feature) siguiendo las reglas de desarrollo del proyecto Questiona.

## Cuándo usar esta skill
Cuando necesites crear una nueva entidad de negocio con su correspondiente API REST y lógica de servicio. Esta skill debe ejecutarse bajo el flujo definido en `workflow-agents.md`.

## Reglas Aplicables
- Uso obligatorio de ramas `feature/nombre_feature`.
- Flujo de subagentes (Lógica -> Creación -> Revisión).
- Carpetas y clases en singular.
- Organización por carpetas de feature.
- Un fichero por clase.
- Uso de mappers para DTOs.
- Código en inglés, Javadoc en español.

## Estructura de la Feature
Al crear una nueva feature llamada `{FeatureName}`, se deben generar los siguientes componentes en la carpeta `src/main/kotlin/es/tresdigits/questiona/back/{featurename}/`:

### 1. Entity (`{FeatureName}Entity.kt`)
Debe extender de `BaseEntity`.

### 2. DTO (`{FeatureName}Dto.kt`)
Debe extender de `BaseDto`.

### 3. Mapper (`{FeatureName}Mapper.kt`)
Debe implementar `BaseMapper<{FeatureName}Entity, {FeatureName}Dto>`.

### 4. Filter (`{FeatureName}Filter.kt`)
Debe extender de `BaseFilter` y añadir campos específicos de búsqueda.

### 5. Repository (`{FeatureName}Repository.kt`)
Interfaz que extiende de `CommonRepository<{FeatureName}Entity>`.

### 6. Service (`{FeatureName}Service.kt`)
Interfaz que extiende de `BaseService<{FeatureName}Dto, {FeatureName}Filter>`.

### 7. Service Implementation (`{FeatureName}ServiceImpl.kt`)
Clase que extiende de `BaseServiceImpl<{FeatureName}Entity, {FeatureName}Dto, {FeatureName}Filter, {FeatureName}Repository>` e implementa `{FeatureName}Service`.
Utiliza `BasePageResponse` para los resultados paginados.
Por defecto, hereda una implementación genérica de `getSpecification` que filtra automáticamente por los campos presentes en el mapa `filters` del DTO de filtro (Strings con LIKE ignore case, otros con igualdad).

### 8. Controller (`{FeatureName}Controller.kt`)
Clase que extiende de `BaseController<{FeatureName}Dto, {FeatureName}Filter>`.
Hereda automáticamente la seguridad `@PreAuthorize` basada en el nombre del controlador:
- Se extrae el nombre del recurso del nombre de la clase (ej: `UserController` -> `USER`).
- Los permisos automáticos son: `{RESOURCE}_READ`, `{RESOURCE}_ALLOW_DELETE`, `{RESOURCE}_COLLABORATOR`.
- Las funciones inline del controlador base ya aplican estos permisos mediante `@PreAuthorize("hasAuthority(read)")`, etc.

## Ejemplo de Implementación de Filtrado

Si la lógica genérica no es suficiente, se puede sobreescribir `getSpecification`:

```kotlin
override fun getSpecification(filter: {FeatureName}Filter): Specification<{FeatureName}Entity> = Specification { root, query, cb ->
    val predicates = mutableListOf<Predicate>()
    // Filtro personalizado adicional
    filter.customField?.let { predicates.add(cb.equal(root.get("custom"), it)) }
    
    // Combinar con la lógica genérica si se desea
    val genericSpec = super.getSpecification(filter).toPredicate(root, query, cb)
    genericSpec?.let { predicates.add(it) }
    
    cb.and(*predicates.toTypedArray())
}
```

## Ejemplo de Plantilla de Código (Spanish Javadoc / English Code)

```kotlin
/**
 * Controlador para gestionar la funcionalidad de {FeatureName}
 */
@RestController
@RequestMapping("/{feature-path}")
class {FeatureName}Controller(
    private val service: {FeatureName}Service
) {
    // Métodos del controlador
}
```

## Pasos para el Agente
1. Identificar el nombre de la funcionalidad en singular.
2. Crear el paquete/directorio bajo la raíz del proyecto.
3. Generar cada uno de los 6 archivos mencionados.
4. Asegurarse de que las entidades usen las propiedades comunes.
