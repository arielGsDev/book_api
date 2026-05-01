---
name: books-crud
description: 'Estándares y directrices detalladas para la implementación de una API RESTful de libros bajo principios de Clean Architecture y persistencia relacional (SQL Server).'
---

# Books CRUD Implementation Rules

Esta skill define el flujo de trabajo estandarizado paso a paso para la construcción de la API de libros. Sigue esta secuencia de implementación rigurosamente para garantizar el desacoplamiento, la mantenibilidad y la calidad del código.

## 1. Definición del Dominio Aislado (Core)
El núcleo de la aplicación no debe tener dependencias de frameworks externos (ni Spring Data, ni Hibernate, ni validadores de Jakarta).
- **Modelo de Dominio:** Crea la clase pura `Book` (POJO/Record).
- **Atributos obligatorios:** `UUID id`, `String name`, `String description`, `String sku`, `BigDecimal price`, `Integer stock`, `String category`, `boolean active`, `String email`, `LocalDateTime createdAt`, `LocalDateTime updatedAt`.
- **Regla estricta:** Prohibido el uso de anotaciones como `@Entity` o `@Table` en esta capa. Las validaciones de estado internas (ej. descontar stock) deben residir como métodos de esta clase.

## 2. Contrato de Repositorio (Puertos)
Define cómo el dominio interactúa con la persistencia sin conocer los detalles de implementación.
- **Interfaz:** Crea `BookRepository` dentro de la capa de dominio.
- **Operaciones requeridas:**
  - `Optional<Book> findById(UUID id)`
  - `List<Book> findAll()`
  - `Book save(Book book)`
  - `Book update(Book book)`
  - `void deleteById(UUID id)`
  - `boolean existsBySku(String sku)`
  - `boolean existsBySkuAndIdNot(String sku, UUID id)`
  - `List<Book> findByNameContainingIgnoreCase(String name)`
  - `List<Book> findByEmailContainingIgnoreCase(String email)`
  - `List<Book> findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(String name, String email)`

## 3. Implementación de Persistencia (Adaptadores)
Implementación concreta utilizando la tecnología requerida.
- **Base de Datos y Tabla:** El sistema se conectará a la base de datos `books_api` y administrará la tabla `books`.
- **Entidad de Persistencia:** Crea la clase `BookEntity` en la capa de infraestructura. Aquí **sí** debes utilizar las anotaciones de JPA (`@Entity`, `@Table(name = "books")`, `@Id`, `@Column`).
- **Implementación Concreta:** Crea la clase `BookRepositoryImpl` que implemente la interfaz `BookRepository` del dominio. Esta clase encapsulará el uso de `JpaRepository` de Spring Data.

## 4. Objetos de Transferencia de Datos (DTOs)
Protege la capa de dominio asegurando que la entidad nunca se exponga en los endpoints REST.
- **`CreateBookRequest`:** Campos estrictamente necesarios para la creación (`name`, `description`, `sku`, `price`, `stock`, `category`, `active`, `email`). La validación es manual en la capa de servicio (no se usan anotaciones en DTOs).
- **`UpdateBookRequest`:** Campos permitidos para modificación completa o parcial. Para `PATCH`, solo aplicar los campos enviados.
- **`BookResponse`:** Formato estandarizado de salida que incluye todos los datos públicos del libro, junto con su `id` y las fechas de auditoría (`createdAt`, `updatedAt`).

## 5. Mapeo Manual Explicito
Para garantizar control total, evitar comportamientos ocultos y facilitar el debugging, se prohíbe el uso de librerías de auto-mapeo (como MapStruct o ModelMapper).
- **Clase Mapper:** Crea un componente `BookApplicationMapper` encargado de todas las transformaciones de DTO <-> dominio.
- **Transformaciones a implementar:**
  - *Request a Dominio:* `toDomain(CreateBookRequest request)`
  - *Dominio a Response:* `toResponse(Book book)`
  - *Aplicar actualizacion total:* `applyUpdate(Book book, UpdateBookRequest request)`
  - *Aplicar actualizacion parcial:* `applyPatch(Book book, UpdateBookRequest request)`

## 6. Casos de Uso / Servicios (Aplicación)
Orquesta la lógica de negocio conectando el dominio con el repositorio.
- **Servicio:** Crea la clase `BookService` e inyecta la interfaz `BookRepository` (nunca la implementación concreta de JPA).
- **Reglas a aplicar:**
  - **Creación:** Validar campos requeridos (incluye `email`) y que el SKU no exista llamando a `existsBySku`. Asignar `createdAt` y `updatedAt`.
  - **Actualizacion (PUT):** Validar requeridos, aplicar cambios, verificar `existsBySkuAndIdNot` y persistir.
  - **Actualizacion parcial (PATCH):** Validar solo los campos enviados, verificar `existsBySkuAndIdNot` si se envia `sku`, aplicar patch y persistir.
  - **Busqueda:** Si se recibe `name` o `email`, filtrar con los repositorios `findBy*`.
  - **Eliminacion:** Verificar previamente la existencia del registro. Lanzar una excepcion si no se encuentra.

## 7. Contrato REST (Controladores)
Exposición de la API siguiendo convenciones estrictas de REST.
- **Ruta Base:** `@RequestMapping("/api/v1/books")`
- **Endpoints obligatorios:**
  - `POST /` : Recibe `CreateBookRequest`. Retorna código HTTP `201 Created` y el `BookResponse`.
  - `GET /{id}` : Retorna código HTTP `200 OK` con el detalle del libro.
  - `GET /` : Retorna código HTTP `200 OK` con la lista de libros.
  - `GET /search?name=...&email=...` : Retorna código HTTP `200 OK` con la lista filtrada (al menos uno requerido).
  - `PUT /{id}` : Recibe `UpdateBookRequest`. Retorna código HTTP `200 OK` con la información actualizada.
  - `PATCH /{id}` : Recibe `UpdateBookRequest` parcial. Retorna código HTTP `200 OK`.
  - `DELETE /{id}` : Elimina el registro. Retorna código HTTP `200 OK` con respuesta estandarizada.

## 8. Manejo Global de Excepciones
Garantiza que el cliente reciba respuestas HTTP legibles y estandarizadas ante errores.
- **Controller Advice:** Implementa un `@RestControllerAdvice` o interceptor equivalente.
- **Mapeo de Errores:**
  - Errores de validacion -> `400 Bad Request`.
  - Libro no encontrado -> `404 Not Found`.
  - Violaciones de negocio (ej. SKU ya registrado) -> `409 Conflict`.
  - Errores internos de infraestructura -> `500 Internal Server Error`.
