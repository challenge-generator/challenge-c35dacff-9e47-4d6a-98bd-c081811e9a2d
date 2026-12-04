# AGENTS.md

Instrucciones para el agente de IA que abra este repositorio (Claude Code, Cursor, Codex, Copilot, Gemini). Se cargan solas: no hay que pegar nada en ningun chat.

## Que es este repositorio

Es el codigo base de un reto de aprendizaje de Pragma: **Desarrollo de API REST para gestión de inventario**.

| | |
|---|---|
| Tema | API REST de inventario con validaciones |
| Nivel | junior-l2 |
| Chapter | Backend |
| Especialidad | Java |
| Stack | Java / Spring Boot 3.5 |
| Patron arquitectonico | capas estándar |
| Tiempo estimado | 8 horas |

## Receta del stack

Esqueleto obligatorio:

- `pom.xml en la raiz`
- `clase con @SpringBootApplication`
- `application.yml en src/main/resources`
- `capa de dominio con entidades y puertos`
- `capa de aplicacion con casos de uso`
- `capa de infraestructura con adaptadores y @RestController`

Trampas conocidas:

- TODA `<version>` del pom va con tres segmentos: la del parent (ej. `3.5.6`) y la de cada dependencia que la lleve (ej. Resilience4j `2.2.0`). `3.4` y `2.0` no existen como artefacto y el build muere resolviendo dependencias.
- Las dependencias que el parent POM gestiona van SIN `<version>`: `spring-boot-starter-web`, `-data-jpa`, `-validation`, `-test`, etc.
- Resilience4j publica un artefacto por linea de Spring Boot. Con Spring Boot 3 va `resilience4j-spring-boot3` con version de tres segmentos (ej. `2.2.0`, no `2.0`). `resilience4j-spring-boot2` es de Spring Boot 2 y rompe el arranque.
- Si usas anotaciones de validacion (`@NotNull`, `@Size`, `@Positive`) declara `spring-boot-starter-validation`: el starter web no las trae.
- El `spring-boot-maven-plugin` tiene que estar en `<build><plugins>` o no se empaqueta ejecutable.
- Spring Boot 3 usa `jakarta.*`, nunca `javax.*`.
- Cada archivo empieza con su `package` y con un `import` por cada clase del proyecto que viva en otro paquete. Usar `PaymentService` desde `infrastructure` sin `import com.x.application.PaymentService` no compila.

Dependencias:

- org.springframework.boot:spring-boot-starter-web
- org.springframework.boot:spring-boot-starter-test
- org.mockito:mockito-core
- org.mockito:mockito-junit-jupiter
- org.postgresql:postgresql
- org.projectlombok:lombok
- org.springframework.boot:spring-boot-starter-data-jpa
- org.springframework.boot:spring-boot-starter-validation

## Tu tarea

Dejar este proyecto en estado **verificable**: que el comando de verificacion corra sin errores. Escribi los archivos en disco, en este repositorio. No generes ZIPs ni archivos adjuntos.

En orden:

1. Corre `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` y mira que falla.
2. Completa lo que falte de la lista de abajo: manifiesto de dependencias, punto de entrada, capa de interfaz y las capas del patron declarado.
3. Arregla SOLO los errores que impiden compilar o arrancar.
4. Volve a correr `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` hasta que pase.
5. Pará ahí.

## Regla dura: las fases son trabajo del humano

**PROHIBIDO implementar los entregables de las fases.** El valor del reto esta en que la persona los resuelva. Tu trabajo es que tenga un proyecto que arranca; el hueco pedagogico se queda como esta.

No resuelvas nada de esto:

- **Fase 1 — Implementación de la funcionalidad básica**: Servicio REST funcional que permite registrar productos con las validaciones mencionadas.
- **Fase 2 — Adición de pruebas unitarias**: Pruebas unitarias que verifican el correcto funcionamiento del servicio REST.
- **Fase 3 — Refactorización y optimización**: Código refactorizado con mejor separación de responsabilidades y validaciones optimizadas.

Distincion operativa:

- **Arreglar** (si): import faltante, tipo que no existe, dependencia sin declarar, error de sintaxis, archivo referenciado que no existe.
- **No tocar** (no): logica de negocio incompleta, validaciones ausentes, secretos hardcodeados, APIs deprecadas que funcionan, concurrencia insegura, patrones mejorables. Eso es lo que la persona tiene que encontrar.

## Superficie de practica (NO completes)

Estos archivos SON el ejercicio de la persona. No los implementes; deja stubs. No toques la logica que el reto pide completar.

- [ ] `src/main/java/application/services/ProductService.java` — La pieza p1 (Implementación de lógica de negocio para registro de productos, fase f1) vive aqui: este archivo es su unico dueno (blueprint v2).
- [ ] `src/main/java/application/controllers/ProductController.java` — La pieza p2 (Exposición de endpoints REST para registro de productos, fase f1) vive aqui: este archivo es su unico dueno (blueprint v2).
- [ ] `src/main/java/application/validators/ProductValidator.java` — La pieza p4 (Centralización de reglas de validación, fase f3) vive aqui: este archivo es su unico dueno (blueprint v2).

## Mapa de fases

La **Fase 0** es clonar el repositorio, instalar dependencias y correr las pruebas de aceptacion: todas fallan porque la logica de cada pieza esta pendiente.

| Fase | Pieza (skill) | Archivo:simbolo | Criterios | Prueba | Comando |
|------|---------------|-----------------|-----------|--------|---------|
| f1 — Implementación de la funcionalidad básica | Implementación de lógica de negocio para registro de productos | `src/main/java/application/services/ProductService.java:ProductService` | El servicio debe permitir registrar un producto con nombre, descripción, precio y cantidad.; El servicio debe validar que el precio sea positivo y la cantidad no negativa.; El servicio debe responder con error si algún campo obligatorio falta o es inválido. | — | — |
| f1 — Implementación de la funcionalidad básica | Exposición de endpoints REST para registro de productos | `src/main/java/application/controllers/ProductController.java:ProductController` | El servicio debe permitir registrar un producto con nombre, descripción, precio y cantidad.; El servicio debe validar que el precio sea positivo y la cantidad no negativa.; El servicio debe responder con error si algún campo obligatorio falta o es inválido. | — | — |
| f2 — Adición de pruebas unitarias | Pruebas unitarias para lógica de negocio | — | Deben existir pruebas unitarias para el servicio de productos que cubran casos de éxito y error.; Las pruebas deben verificar las validaciones de campos obligatorios y formatos. | — | — |
| f3 — Refactorización y optimización | Centralización de reglas de validación | `src/main/java/application/validators/ProductValidator.java:ProductValidator` | El código debe estar refactorizado con responsabilidades claras y separadas.; Las validaciones deben estar centralizadas en una pieza dedicada.; Las pruebas unitarias deben seguir pasando tras la refactorización. | — | — |

## Pruebas de aceptacion y ubicacion de la logica

Las pruebas de aceptacion (columna "Prueba" de la tabla) son de **solo lectura**: definen que significa "listo". No las edites, no las borres y no les agregues `skip`; lo que se resuelve es el codigo de cada pieza.

La logica de cada pieza va en su archivo; no la muevas a otro.

## Lo que falta y tenes que completar

### Imports sin uso (1) — no rompen la compilacion

Limpieza opcional: el proyecto compila igual con ellos.

- `src/main/java/application/services/ProductService.java` — `Product`

### Presentes (12)

- `src/main/java/Application.java`
- `pom.xml`
- `src/main/java/domain/models/Product.java`
- `src/main/java/domain/ports/ProductRepository.java`
- `src/main/java/application/dto/ProductRequest.java`
- `src/main/java/application/dto/ProductResponse.java`
- `src/main/java/application/services/ProductService.java`
- `src/main/java/application/controllers/ProductController.java`
- `src/main/java/application/validators/ProductValidator.java`
- `src/main/java/infrastructure/repositories/ProductRepositoryImpl.java`
- `src/main/resources/application.yml`
- `src/main/java/resources/application.yml`

### Capas del patron declarado

Son las capas que la propuesta arquitectonica plantea, marcadas segun existan hoy en el repo. Orientan donde poner el codigo nuevo; no son una condicion para compilar.

- `src/main/java/com/inventory/application` (ausente)
- `src/main/java/com/inventory/application/services` (ausente)
- `src/main/java/com/inventory/application/controllers` (ausente)
- `src/main/java/com/inventory/application/dto` (ausente)
- `src/main/java/com/inventory/application/validators` (ausente)
- `src/main/java/com/inventory/domain` (ausente)
- `src/main/java/com/inventory/domain/models` (ausente)
- `src/main/java/com/inventory/domain/ports` (ausente)
- `src/main/java/com/inventory/infrastructure` (ausente)
- `src/main/java/com/inventory/infrastructure/repositories` (ausente)
- `src/main/resources` (presente)
- `src/test/java/com/inventory/application/services` (ausente)
- `src/test/java/com/inventory/application/controllers` (ausente)

## Verificacion

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

El comando tiene que pasar SIN implementar los archivos de la superficie de practica: solo andamiaje.

Ese comando pasando es la definicion de "terminado" para vos.

## Convenciones que tenes que respetar

- Un solo ecosistema: no declares librerias de otro lenguaje ni mezcles gestores de paquetes.
- Toda libreria que uses tiene que estar declarada en el manifiesto de dependencias.
- Todo import declarado tiene que usarse; todo tipo usado tiene que existir o venir de una dependencia declarada.
- El patron es **capas estándar**: los contratos (interfaces, puertos) los define la capa interna y los implementa la externa, nunca al revés.
- Los archivos que crees llevan implementacion real, no stubs: sin `TODO`, sin cuerpos vacios, sin `// getters y setters`.

## Contexto del candidato

Sirve para calibrar el nivel del codigo, no para resolver las fases.

- Perfil: Chapter Backend, Especialidad Desarrollador, Tecnología Java, Junior L2
- Brecha que el reto ataca: Construir un servicio REST con pruebas unitarias

---

*Generado por Challenge Generator — Pragma. `README.md` tiene el enunciado completo del reto para la persona. `PROMPT_MEJORA.md` es la variante para pegar en un chat, si se prefiere ese flujo.*
