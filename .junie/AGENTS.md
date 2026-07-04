# Reglas de Desarrollo del Proyecto

## Información General
Este archivo contiene las directrices de desarrollo para el proyecto Questiona. El agente debe seguir estas reglas estrictamente.

## Reglas de Desarrollo
1. **Kotlin MVC**: Se trabaja en Kotlin utilizando el patrón MVC (Model-View-Controller). **No** se deben utilizar corrutinas.
2. **Singularidad**: Todas las carpetas y clases (excepto las de propiedades) deben nombrarse en singular.
3. **Metodología de Features**: Se utiliza una organización por funcionalidades (features). Cada carpeta de feature debe estar dentro de la carpeta `feature/` y debe contener su propio:
   - Controller
   - Service
   - Entity
   - Repository
   - DTO
   - Mapper (si aplica)
4. **Ficheros Separados**: Cada clase, interfaz o componente debe estar en su propio fichero independiente, incluso si solo contiene una línea de código.
5. **Mappers y DTOs**: 
   - Está prohibido trabajar directamente con Entidades fuera de la capa de persistencia/servicio interno.
   - Para pasar de Entity a DTO se debe crear y utilizar una clase Mapper específica.
6. **Propiedades Comunes de Entidades**: Todas las entidades deben extender de `BaseEntity` que incluye las siguientes propiedades gestionadas por auditoría JPA:
   - `id`
   - `isActive`
   - `createdAt` (anotada con `@CreatedDate`)
   - `createdBy` (anotada con `@CreatedBy`)
   - `updatedAt` (anotada con `@LastModifiedDate`)
   - `updatedBy` (anotada con `@LastModifiedBy`)
7. **DTOs y Mappers Comunes**:
   - Los DTOs deben extender de `BaseDto`.
   - Los Mappers deben implementar la interfaz `BaseMapper`.
8. **Servicios y Controladores Comunes**:
   - Los servicios deben implementar `BaseService` y preferiblemente extender de `BaseServiceImpl` para reutilizar la lógica CRUD y de paginación.
   - El filtrado y ordenación se realiza mediante `BaseFilter` y `JpaSpecification`.
   - Se incluye un motor de filtrado genérico en `BaseServiceImpl` que procesa automáticamente el mapa `filters` de `BaseFilter`:
     - Los nulos se ignoran.
     - Los campos de tipo `String` aplican un `LIKE` con `toLowerCase`.
     - El resto de tipos aplican una comparación de igualdad.
     - Todas las condiciones se unen mediante `AND`.
   - La paginación debe utilizar `BasePageResponse` en lugar de la clase `Page` de Spring.
   - Los controladores deben extender de `BaseController` para exponer los endpoints estándar (GET, POST, PUT, DELETE).
   - Los controladores utilizan seguridad mediante `@PreAuthorize` con permisos basados en el nombre del recurso (ej. `USER_READ`, `USER_ALLOW_DELETE`, `USER_COLABORATOR`).
9. **Persistencia**:
   - Las entidades se crean automáticamente al compilar/arrancar el proyecto (Hibernate auto-ddl).
   - Los repositorios deben extender de `CommonRepository` para incluir soporte de `JpaSpecificationExecutor`.
10. **Modificadores de Acceso**: No es necesario utilizar la palabra clave `open` en clases o propiedades de entidades, ya que el plugin `all-open` está configurado para gestionarlo automáticamente.
11. **Configuración**: Todos los temas de configuración (seguridad, asincronía, bases de datos, etc.) deben ir dentro de la carpeta `config`.
12. **Componentes Comunes**: Los servicios, utilidades y clases comunes deben estar dentro de la carpeta `common`.
13. **Estrategia de Testing**:
    - Solo realizar tests de servicios clave.
    - No realizar tests de funcionalidades básicas de base de datos (guardar, eliminar) si no son críticas.
14. **Funciones Inline**: Todas las funciones de una sola línea (inline) deben utilizar la sintaxis de igualdad (`=`) en lugar de bloques con llaves `{}`.
15. **Metodología de Trabajo y Git**:
   - Siempre que se solicite una nueva funcionalidad (feature), se debe crear una rama Git con el formato `feature/nombre_feature`.
   - Al finalizar, todos los cambios realizados deben añadirse al commit.
   - El proceso de desarrollo se divide en tres fases/agentes internos:
     1. **Lógica**: Definir cómo se implementará la funcionalidad.
     2. **Creación**: Implementar el código basado en la lógica.
     3. **Revisión**: Validar que el código cumple con todas las reglas.
   - Es obligatorio consultar al usuario antes de proceder a la creación del código si la lógica propuesta es correcta.
16. **Idioma**:
    - Código (nombres de variables, clases, métodos, etc.): **Siempre en inglés**.
    - JavaDoc/Comentarios: **Siempre en español**.
17. **Dependencias Cíclicas y Llamadas entre Servicios**:
    - Está prohibido crear dependencias cíclicas entre componentes.
    - Si existe una dependencia cíclica entre configuraciones o beans, se debe extraer el elemento común a una clase de configuración independiente (ej. `PasswordConfig`).
    - **En general, los servicios de base de datos no deben llamarse entre sí**. Para obtener datos de otra entidad, se debe llamar directamente al `Repository` correspondiente. Esto aplica tanto a servicios de infraestructura/seguridad (`AuthService`, `JwtFilter`, `UserDetailsService`) como a servicios de funcionalidad (features).

## Estructura de Directorios Recomendada
- `src/main/kotlin/es/tresdigits/questiona/back/`
  - `common/`: Clases y utilidades comunes.
  - `config/`: Configuraciones del framework.
  - `feature/`: Directorio raíz de funcionalidades.
    - `nombre_feature/`: Carpeta específica por funcionalidad.
      - `FeatureController.kt`
      - `FeatureService.kt`
      - `FeatureEntity.kt`
      - `FeatureRepository.kt`
      - `FeatureDto.kt`
      - `FeatureMapper.kt`
