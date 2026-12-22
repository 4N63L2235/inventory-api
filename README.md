# InventoryAPI

API REST para administrar productos, controlar existencias y detectar productos con inventario bajo.

Proyecto desarrollado como parte de mi portafolio profesional Backend Java.

## Tecnologías utilizadas

- Java 21
- Spring Boot 3.5.7
- Spring Web
- Spring Data JPA
- Bean Validation
- MySQL
- Swagger / OpenAPI
- Maven

## Funcionalidades

- Registrar productos.
- Consultar todos los productos.
- Buscar productos por ID.
- Actualizar información de productos.
- Eliminar productos.
- Buscar productos por nombre.
- Agregar existencias al inventario.
- Retirar existencias del inventario.
- Detectar automáticamente productos con stock bajo.

## Requisitos

- Java JDK 21.
- MySQL 8 o superior.
- Maven.

## Configuración e instalación

1. Clonar el repositorio:

   ```bash
   git clone https://github.com/4N63L2235/inventory-api.git
   ```

2. Entrar al directorio:

   ```bash
   cd inventory-api
   ```

3. Configurar las variables de entorno:

   - `DB_URL`: dirección de conexión a MySQL.
   - `DB_USERNAME`: usuario de MySQL.
   - `DB_PASSWORD`: contraseña de MySQL.

   La configuración predeterminada utiliza la base de datos `inventoryapi_db`.

4. Ejecutar el proyecto:

   ```bash
   mvn spring-boot:run
   ```

5. Abrir Swagger:

   http://localhost:8080/swagger-ui/index.html

## Endpoints principales

| Método | Endpoint | Descripción |
|---|---|---|
| POST | `/api/products` | Registrar producto |
| GET | `/api/products` | Consultar productos |
| GET | `/api/products/{id}` | Buscar producto por ID |
| PUT | `/api/products/{id}` | Actualizar producto |
| DELETE | `/api/products/{id}` | Eliminar producto |
| GET | `/api/products/search?q=teclado` | Buscar productos |
| GET | `/api/products/low-stock` | Consultar productos con stock bajo |
| POST | `/api/products/{id}/stock/add` | Agregar existencias |
| POST | `/api/products/{id}/stock/remove` | Retirar existencias |

## Ejemplo de registro

```json
{
  "sku": "PROD-001",
  "name": "Teclado Logitech",
  "description": "Teclado USB para computadora",
  "price": 350.00,
  "stock": 20,
  "minimumStock": 5
}
```

## Control de inventario

El sistema identifica automáticamente los productos cuyo stock es menor o igual al mínimo establecido, permitiendo detectar cuándo es necesario reabastecer mercancía.

## Base de datos

MySQL almacena la información de los productos y sus existencias. La persistencia se gestiona mediante Spring Data JPA e Hibernate.

## Autor

Desarrollado por **Ángel Adolfo Mis Cahuich**.

Proyecto de práctica profesional orientado al desarrollo Backend con Java y Spring Boot.