# Documentación API RESTful - Sistema de Gestión de Productos

**Tema:** Servicios Web RESTful Seguros con Spring Boot y Spring Security  
**Autor:** Nilton Fernando Condori Quispe  
**Código:** 20220229

---

## Información General

### Base URL
```
http://localhost:8080/api/product
```

### Autenticación
Todos los endpoints requieren **autenticación básica HTTP (Basic Auth)**.

**Credenciales:**
- **Usuario:** `noha`
- **Contraseña:** `123456`

### Headers Requeridos
```
Authorization: Basic bm9oYToxMjM0NTY=
Content-Type: application/json
```

---

## Endpoints del API

### 1. Listar Todos los Productos

Obtiene la lista completa de productos disponibles en el sistema.

#### Método HTTP y URL
```
GET /api/product
```

#### Argumentos de Entrada
Ninguno.

#### Argumentos de Salida

**Estructura JSON (Array de Productos):**
```json
[
  {
    "id": 1,
    "productName": "Chais",
    "supplier": {
      "id": 1,
      "supplierName": "Exotic Liquid",
      "contactName": "Charlotte Cooper",
      "address": "49 Gilbert St.",
      "city": "London",
      "postalCode": "EC1 4SD",
      "country": "UK",
      "phone": "(171) 555-2222"
    },
    "category": {
      "id": 1,
      "categoryName": "Beverages",
      "description": "Soft drinks, coffees, teas, beers, and ales"
    },
    "unit": "10 boxes x 20 bags",
    "price": 18.00
  },
  {
    "id": 2,
    "productName": "Chang",
    "supplier": { ... },
    "category": { ... },
    "unit": "24 - 12 oz bottles",
    "price": 19.00
  }
]
```

#### Códigos de Estado HTTP

| Código | Descripción |
|--------|-------------|
| `200 OK` | Solicitud exitosa. Retorna el array de productos. |
| `401 Unauthorized` | Credenciales no proporcionadas o inválidas. |

#### Ejemplo de Uso

**Request:**
```bash
curl -X GET http://localhost:8080/api/product \
  -H "Authorization: Basic bm9oYToxMjM0NTY=" \
  -H "Content-Type: application/json"
```

**Response (200 OK):**
```json
[
  {
    "id": 1,
    "productName": "Chais",
    "supplier": { ... },
    "category": { ... },
    "unit": "10 boxes x 20 bags",
    "price": 18.00
  }
]
```

---

### 2. Obtener Producto por ID

Obtiene la información detallada de un producto específico mediante su identificador único.

#### Método HTTP y URL
```
GET /api/product/{id}
```

#### Argumentos de Entrada

| Parámetro | Tipo | Ubicación | Descripción | Requerido |
|-----------|------|-----------|-------------|-----------|
| `id` | Integer | Path | Identificador único del producto | Sí |

#### Argumentos de Salida

**Estructura JSON (Éxito):**
```json
{
  "result": "success",
  "product": {
    "id": 1,
    "productName": "Chais",
    "supplier": {
      "id": 1,
      "supplierName": "Exotic Liquid",
      "contactName": "Charlotte Cooper",
      "address": "49 Gilbert St.",
      "city": "London",
      "postalCode": "EC1 4SD",
      "country": "UK",
      "phone": "(171) 555-2222"
    },
    "category": {
      "id": 1,
      "categoryName": "Beverages",
      "description": "Soft drinks, coffees, teas, beers, and ales"
    },
    "unit": "10 boxes x 20 bags",
    "price": 18.00
  }
}
```

**Estructura JSON (Error):**
```json
{
  "result": "failure",
  "msg": "Descripción del error"
}
```

#### Códigos de Estado HTTP

| Código | Descripción |
|--------|-------------|
| `200 OK` | Producto encontrado exitosamente. |
| `400 Bad Request` | El ID proporcionado no es un número válido. |
| `401 Unauthorized` | Credenciales no proporcionadas o inválidas. |
| `404 Not Found` | No existe un producto con el ID especificado. |

#### Ejemplos de Uso

**Request (Éxito):**
```bash
curl -X GET http://localhost:8080/api/product/1 \
  -H "Authorization: Basic bm9oYToxMjM0NTY=" \
  -H "Content-Type: application/json"
```

**Response (200 OK):**
```json
{
  "result": "success",
  "product": {
    "id": 1,
    "productName": "Chais",
    "supplier": { ... },
    "category": { ... },
    "unit": "10 boxes x 20 bags",
    "price": 18.00
  }
}
```

**Request (ID no numérico):**
```bash
curl -X GET http://localhost:8080/api/product/abc \
  -H "Authorization: Basic bm9oYToxMjM0NTY="
```

**Response (400 Bad Request):**
```json
{
  "result": "failure",
  "msg": "El id debe ser numérico"
}
```

**Request (Producto no existe):**
```bash
curl -X GET http://localhost:8080/api/product/99999 \
  -H "Authorization: Basic bm9oYToxMjM0NTY="
```

**Response (404 Not Found):**
```json
{
  "result": "failure",
  "msg": "No existe el producto con id 99999"
}
```

---

### 3. Eliminar Producto por ID

Elimina permanentemente un producto del sistema mediante su identificador único.

#### Método HTTP y URL
```
DELETE /api/product/{id}
```

#### Argumentos de Entrada

| Parámetro | Tipo | Ubicación | Descripción | Requerido |
|-----------|------|-----------|-------------|-----------|
| `id` | Integer | Path | Identificador único del producto a eliminar | Sí |

#### Argumentos de Salida

**Estructura JSON (Éxito):**
```json
{
  "result": "success",
  "msg": "Producto eliminado correctamente"
}
```

**Estructura JSON (Error):**
```json
{
  "result": "failure",
  "msg": "Descripción del error"
}
```

#### Códigos de Estado HTTP

| Código | Descripción |
|--------|-------------|
| `200 OK` | Producto eliminado exitosamente. |
| `400 Bad Request` | El ID proporcionado no es un número válido. |
| `401 Unauthorized` | Credenciales no proporcionadas o inválidas. |
| `404 Not Found` | No existe un producto con el ID especificado. |

#### Ejemplos de Uso

**Request (Éxito):**
```bash
curl -X DELETE http://localhost:8080/api/product/77 \
  -H "Authorization: Basic bm9oYToxMjM0NTY=" \
  -H "Content-Type: application/json"
```

**Response (200 OK):**
```json
{
  "result": "success",
  "msg": "Producto eliminado correctamente"
}
```

**Request (ID no numérico):**
```bash
curl -X DELETE http://localhost:8080/api/product/xyz \
  -H "Authorization: Basic bm9oYToxMjM0NTY="
```

**Response (400 Bad Request):**
```json
{
  "result": "failure",
  "msg": "El id debe ser numérico"
}
```

**Request (Producto no existe):**
```bash
curl -X DELETE http://localhost:8080/api/product/99999 \
  -H "Authorization: Basic bm9oYToxMjM0NTY="
```

**Response (404 Not Found):**
```json
{
  "result": "failure",
  "msg": "No existe el producto con id 99999"
}
```

---

## Modelos de Datos

### Product (Producto)

| Campo | Tipo | Descripción |
|-------|------|-------------|
| `id` | Integer | Identificador único del producto |
| `productName` | String | Nombre del producto |
| `supplier` | Supplier | Proveedor del producto |
| `category` | Category | Categoría del producto |
| `unit` | String | Unidad de medida / empaque |
| `price` | Decimal | Precio del producto |

### Supplier (Proveedor)

| Campo | Tipo | Descripción |
|-------|------|-------------|
| `id` | Integer | Identificador único del proveedor |
| `supplierName` | String | Nombre del proveedor |
| `contactName` | String | Nombre del contacto |
| `address` | String | Dirección |
| `city` | String | Ciudad |
| `postalCode` | String | Código postal |
| `country` | String | País |
| `phone` | String | Teléfono |

### Category (Categoría)

| Campo | Tipo | Descripción |
|-------|------|-------------|
| `id` | Integer | Identificador único de la categoría |
| `categoryName` | String | Nombre de la categoría |
| `description` | String | Descripción de la categoría |

---

## Seguridad

### Configuración de Spring Security

El API utiliza **Spring Security** con las siguientes configuraciones:

- **Tipo de Autenticación:** HTTP Basic Authentication
- **Gestión de Sesiones:** Stateless (sin estado)
- **CSRF:** Deshabilitado (apropiado para APIs REST)
- **Rutas Protegidas:** Todas las rutas bajo `/api/product/**`

### Manejo de Errores de Autenticación

Cuando las credenciales no son proporcionadas o son incorrectas:

**Response (401 Unauthorized):**
```json
{
  "timestamp": "2025-11-14T10:30:00.000+00:00",
  "status": 401,
  "error": "Unauthorized",
  "path": "/api/product"
}
```

---

## Resumen de Endpoints

| Método | Endpoint | Descripción | Autenticación |
|--------|----------|-------------|---------------|
| GET | `/api/product` | Listar todos los productos | Requerida |
| GET | `/api/product/{id}` | Obtener producto por ID | Requerida |
| DELETE | `/api/product/{id}` | Eliminar producto por ID | Requerida |

---

**Fecha de Documentación:** 14 de Noviembre, 2025  
**Versión del API:** 1.0.0  
**Estado:** Producción
