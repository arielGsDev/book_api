# Books API

Proyecto Spring Boot adaptado al paquete `com.examen.books_api` y al dominio de libros. Incluye un CRUD completo y un endpoint adicional para buscar por nombre o email.

## Stack
- Java 25
- Spring Boot 4.0.6
- Gradle (wrapper)
- Spring Data JPA + SQL Server

## Arquitectura
Estructura por capas (API -> Application -> Domain -> Infrastructure) con mapeadores expl�citos y repositorio puerto/adaptador.

## Endpoints
Base: `/api/v1/books`

- `GET /api/v1/books` Lista todos los libros
- `GET /api/v1/books/{id}` Busca por ID
- `GET /api/v1/books/search?name=...&email=...` Busca por nombre o email (uno de los dos es requerido)
- `POST /api/v1/books` Crea un libro
- `PUT /api/v1/books/{id}` Actualiza un libro completo
- `PATCH /api/v1/books/{id}` Actualiza campos parciales
- `DELETE /api/v1/books/{id}` Elimina un libro

## Modelo de datos
Campos principales del libro:
- `name`, `description`, `sku`, `price`, `stock`, `category`, `active`, `email`

## Configuracion
Archivo: `src/main/resources/application.properties`

Variables clave:
- `spring.datasource.url`
- `spring.datasource.username`
- `spring.datasource.password`

## Ejecutar
```bash
./gradlew.bat bootRun
```

## Probar
```bash
./gradlew.bat test
```

## Notas
- Las validaciones se hacen en la capa de servicio.
- `PATCH` permite actualizar solo los campos enviados.
