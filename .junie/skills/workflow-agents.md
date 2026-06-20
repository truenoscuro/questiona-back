---
name: Workflow Agents
description: Definición del proceso de trabajo con subagentes y gestión de ramas Git.
---
# Skill: Workflow con Subagentes y Git

Esta skill define el proceso de trabajo obligatorio para el desarrollo de nuevas funcionalidades en el proyecto Questiona.

## Proceso de Desarrollo

### 1. Gestión de Ramas (Git)
- Antes de empezar cualquier feature, se debe crear una rama: `git checkout -b feature/nombre_feature`.
- Todos los cambios deben ser commiteados al finalizar la revisión exitosa.

### 2. Roles de los Subagentes

Los detalles específicos de cada agente se encuentran en la carpeta `.junie/agents/`.

#### A. Agente de Pensamiento de Lógica (Logic Agent)
- **Instrucciones**: Ver [.junie/agents/LogicAgent.md](../agents/logic-agent.md).
- **Objetivo**: Diseñar la solución técnica antes de escribir código.
- **Acciones**:
  - Analizar los requerimientos de la feature.
  - Definir qué entidades, DTOs, mappers y servicios son necesarios.
  - Establecer las relaciones entre tablas si aplica.
  - **Punto de Control**: Debe presentar el plan al humano y preguntar: "¿Es correcta esta lógica para continuar?".

#### B. Agente de Creación de Código (Creation Agent)
- **Instrucciones**: Ver [.junie/agents/CreationAgent.md](../agents/creation-agent.md).
- **Objetivo**: Implementar la lógica aprobada.
- **Acciones**:
  - Seguir estrictamente las reglas de Kotlin MVC y sintaxis de igualdad.
  - Crear los ficheros necesarios siguiendo la estructura de features.
  - Pasar el código al Agente de Revisión.

#### C. Agente de Revisión de Código (Review Agent)
- **Instrucciones**: Ver [.junie/agents/ReviewAgent.md](../agents/review-agent.md).
- **Objetivo**: Asegurar la calidad y el cumplimiento de las normas.
- **Acciones**:
  - Verificar que no se usen corrutinas.
  - Validar la nomenclatura en singular.
  - Comprobar que el código esté en inglés y el Javadoc en español.
  - Confirmar el uso de `BaseEntity`, `BaseDto`, `BaseMapper`, etc.
  - Si encuentra errores, el proceso vuelve al Agente de Creación.

## Finalización
- Una vez el código es validado por el Agente de Revisión, se realiza el commit con todos los cambios y se notifica al usuario.
