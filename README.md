# InventoryAPI

API REST desarrollada con Java 21 y Spring Boot 3.5.7. Proyecto de portafolio Backend Junior.

## Tecnologías
- Java 21 / Spring Boot
- Spring Web, Spring Data JPA y Bean Validation
- MySQL
- Swagger / OpenAPI

## Configuración
1. Crea una base de datos MySQL (el proyecto también puede crearla si el usuario tiene permisos): `inventoryapi_db`.
2. Configura variables de entorno `DB_URL`, `DB_USERNAME` y `DB_PASSWORD`, o edita `src/main/resources/application.properties`.
3. Ejecuta `mvn spring-boot:run`.
4. Abre Swagger en `http://localhost:8080/swagger-ui.html`.

## Endpoints principales
POST/GET /api/products · GET/PUT/DELETE /api/products/{id} · POST /api/products/{id}/stock/add · POST /api/products/{id}/stock/remove · GET /api/products/search?q=teclado · GET /api/products/low-stock

## Nota
La versión inicial usa `spring.jpa.hibernate.ddl-auto=update` para facilitar la demostración local. Para producción se recomienda migraciones con Flyway, autenticación, auditoría y configuración segura de secretos.
