# Desarrollo de API REST para gestión de inventario

El sistema de inventario de una tienda en línea requiere un servicio REST que permita la gestión de productos. Los productos tienen un nombre, precio, stock y categoría. El servicio debe validar que los nombres de los productos no sean duplicados y que los precios no sean negativos. Además, debe manejar los casos en los que una validación falle y proporcionar una respuesta adecuada.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | API REST de inventario con validaciones |
| **Nivel** | junior-l2 |
| **Tipo** | practical |
| **Tiempo estimado** | 8 horas |

## Stack

- **Lenguaje:** Java
- **Framework:** Spring Boot 3.5
- **Version:** Java 21

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Tener el proyecto base del reto funcionando en tu máquina: clonar el repositorio, instalar las herramientas y verificar que compila y arranca antes de empezar a practicar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Instala las herramientas para ejecutar el proyecto: JDK 17+ y Maven 3.9+.
- Clona el repositorio del reto (el enlace viene en la entrega del reto y en la sección "Repositorio del Proyecto" del PDF) y ábrelo en tu IDE.
- Instala las dependencias y compila ejecutando `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` en la raíz del repositorio.
- Confirma que el comando termina sin errores: el proyecto arranca y sus pruebas corren.
- Ubica los archivos de práctica: son los que contienen `TODO(reto)` (búscalos en el repositorio). Lee el README.md y el AGENTS.md antes de empezar.

**Entregable:** El proyecto compila/arranca sin errores con `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package`.

<details>
<summary>Pistas de conocimiento</summary>

- Los archivos con `TODO(reto)` son el ejercicio: el resto del repositorio ya está resuelto y no hace falta tocarlo.
- Si el comando de verificación falla, revisa la versión de las herramientas instaladas antes de modificar código.
- AGENTS.md describe el reto, el comando de verificación y las reglas del repositorio.

</details>

### Fase 1: Implementación de la funcionalidad básica

**Objetivo:** Crear un servicio REST que permita registrar productos con validaciones básicas.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Diseña y desarrolla un servicio REST que permita registrar productos con nombre, precio, stock y categoría.
- Implementa las validaciones para asegurar que los nombres de los productos no sean duplicados y que los precios no sean negativos.
- Define cómo el servicio debe responder cuando una validación falle.

**Entregable:** Servicio REST funcional que permite registrar productos con las validaciones mencionadas.

<details>
<summary>Pistas de conocimiento</summary>

- Considera cómo estructurar la información de los productos.
- Piensa en cómo manejar los errores de validación.

</details>

### Fase 2: Adición de pruebas unitarias

**Objetivo:** Agregar pruebas unitarias al servicio REST para asegurar su correcto funcionamiento.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Desarrolla pruebas unitarias para validar el comportamiento del servicio REST.
- Asegura que las pruebas cubran los casos de éxito y los casos de error, incluyendo los fallos de validación.

**Entregable:** Pruebas unitarias que verifican el correcto funcionamiento del servicio REST.

<details>
<summary>Pistas de conocimiento</summary>

- Reflexiona sobre los diferentes escenarios de prueba que debes cubrir.
- Considera cómo simular los fallos de validación en las pruebas.

</details>

### Fase 3: Refactorización y optimización

**Objetivo:** Refactorizar el código para mejorar su legibilidad y rendimiento, y optimizar las validaciones.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Revisar la pieza `ProductService` (p1) para extraer las validaciones a un colaborador exclusivo (`ProductValidator`).
- Asegurar que la nueva pieza `ProductValidator` (p4) tenga responsabilidades exclusivas sobre las reglas de validación.
- Verificar que las pruebas unitarias (p3) sigan pasando tras la refactorización.
- Validar que los casos de aceptación de la fase f1 se mantengan con el código refactorizado.

**Entregable:** Código refactorizado con mejor separación de responsabilidades y validaciones optimizadas.

<details>
<summary>Pistas de conocimiento</summary>

- Busca oportunidades para simplificar el código y mejorar su estructura.
- Considera cómo puedes hacer que las validaciones sean más eficientes.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué es un servicio REST y cómo se utiliza en la gestión de inventarios?
- **paraQueSirve**: ¿Para qué sirven las validaciones en un servicio REST de inventario?
- **comoSeUsa**: ¿Cómo se implementan las validaciones en un servicio REST?
- **erroresComunes**: ¿Cuáles son los errores comunes al implementar un servicio REST con validaciones?
- **queDecisionesImplica**: ¿Qué decisiones debes tomar al refactorizar y optimizar un servicio REST?

## Criterios de Evaluacion

- Implementación de un servicio REST que permite registrar productos con validaciones.
- Desarrollo de pruebas unitarias que verifican el correcto funcionamiento del servicio REST.
- Refactorización y optimización del código del servicio REST.

## Mapa de fases

La **Fase 0** es clonar el repositorio, instalar dependencias y correr las pruebas de aceptacion: todas fallan porque la logica de cada pieza esta pendiente.

| Fase | Pieza (skill) | Archivo:simbolo | Criterios | Prueba | Comando |
|------|---------------|-----------------|-----------|--------|---------|
| f1 — Implementación de la funcionalidad básica | Implementación de lógica de negocio para registro de productos | `src/main/java/application/services/ProductService.java:ProductService` | El servicio debe permitir registrar un producto con nombre, descripción, precio y cantidad.; El servicio debe validar que el precio sea positivo y la cantidad no negativa.; El servicio debe responder con error si algún campo obligatorio falta o es inválido. | — | — |
| f1 — Implementación de la funcionalidad básica | Exposición de endpoints REST para registro de productos | `src/main/java/application/controllers/ProductController.java:ProductController` | El servicio debe permitir registrar un producto con nombre, descripción, precio y cantidad.; El servicio debe validar que el precio sea positivo y la cantidad no negativa.; El servicio debe responder con error si algún campo obligatorio falta o es inválido. | — | — |
| f2 — Adición de pruebas unitarias | Pruebas unitarias para lógica de negocio | — | Deben existir pruebas unitarias para el servicio de productos que cubran casos de éxito y error.; Las pruebas deben verificar las validaciones de campos obligatorios y formatos. | — | — |
| f3 — Refactorización y optimización | Centralización de reglas de validación | `src/main/java/application/validators/ProductValidator.java:ProductValidator` | El código debe estar refactorizado con responsabilidades claras y separadas.; Las validaciones deben estar centralizadas en una pieza dedicada.; Las pruebas unitarias deben seguir pasando tras la refactorización. | — | — |

## Pruebas de aceptacion

Las pruebas de aceptacion (columna "Prueba" de la tabla) son de **solo lectura**: definen que significa "listo". No las edites, no las borres y no les agregues `skip`; lo que se resuelve es el codigo de cada pieza.

## Verificacion

El proyecto esta listo para trabajar cuando este comando corre sin errores:

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

---

*Reto generado automaticamente por Challenge Generator - Pragma*
