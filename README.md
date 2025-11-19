# 📚 Documentación de API - Franchise API



## 📡 Información General

**Base URL:** `http://localhost:8080/api`

**Formato de Respuesta:** JSON

**Content-Type:** `application/json`

**Arquitectura:** Reactiva (WebFlux con R2DBC)


## 🏢 Endpoints de Franquicias

### 1. Crear Franquicia

Crea una nueva franquicia en el sistema.

**Endpoint:** `POST /api/franchises`

**Request Body:**
```json
{
  "name": "Frisby"
}
```

**Validaciones:**
- `name`: Requerido, no puede estar vacío
- `name`: Debe ser único en el sistema

**Response Success (201 Created):**
```json
{
  "id": 1,
  "name": "Frisby"
}
```

**Response Error (400 Bad Request):**
```json
"Franchise with name Frisby already exists"
```

**Ejemplo cURL:**
```bash
curl -X POST http://localhost:8080/api/franchises \
  -H "Content-Type: application/json" \
  -d '{"name":"Frisby"}'
```

---

### 2. Obtener Todas las Franquicias

Retorna un listado de todas las franquicias.

**Endpoint:** `GET /api/franchises`

**Request:** No requiere parámetros

**Response Success (200 OK):**
```json
[
  {
    "id": 1,
    "name": "Frisby"
  },
  {
    "id": 2,
    "name": "Burger King"
  }
]
```

**Ejemplo cURL:**
```bash
curl http://localhost:8080/api/franchises
```

---

### 3. Obtener Franquicia por ID

Retorna los detalles de una franquicia específica.

**Endpoint:** `GET /api/franchises/{id}`

**Path Parameters:**
- `id` (Long): ID de la franquicia

**Response Success (200 OK):**
```json
{
  "id": 1,
  "name": "Frisby"
}
```

**Response Error (400 Bad Request):**
```json
"Franchise not found with id: 999"
```

**Ejemplo cURL:**
```bash
curl http://localhost:8080/api/franchises/1
```

---

### 4. Actualizar Nombre de Franquicia

Actualiza el nombre de una franquicia existente.

**Endpoint:** `PATCH /api/franchises/{id}`

**Path Parameters:**
- `id` (Long): ID de la franquicia

**Request Body:**
```json
{
  "name": "Frisby Premium"
}
```

**Response Success (200 OK):**
```json
{
  "id": 1,
  "name": "Frisby Premium"
}
```

**Response Error (400 Bad Request):**
```json
"Franchise not found with id: 999"
```

**Ejemplo cURL:**
```bash
curl -X PATCH http://localhost:8080/api/franchises/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"McDonald'\''s Premium"}'
```

---

## 🏪 Endpoints de Sucursales

### 1. Crear Sucursal

Crea una nueva sucursal asociada a una franquicia.

**Endpoint:** `POST /api/branches`

**Request Body:**
```json
{
  "name": "Sucursal Centro",
  "franchiseId": 1
}
```

**Validaciones:**
- `name`: Requerido, no puede estar vacío
- `franchiseId`: Requerido, debe existir en el sistema
- Combinación `name + franchiseId` debe ser única

**Response Success (201 Created):**
```json
{
  "id": 1,
  "name": "Sucursal Centro",
  "franchiseId": 1
}
```

**Response Error (400 Bad Request):**
```json
"Branch with name 'Sucursal Centro' already exists in this franchise"
// O
"Franchise not found with id: 999"
```

**Ejemplo cURL:**
```bash
curl -X POST http://localhost:8080/api/branches \
  -H "Content-Type: application/json" \
  -d '{"name":"Sucursal Centro","franchiseId":1}'
```

---

### 2. Obtener Sucursal por ID

Retorna los detalles de una sucursal específica.

**Endpoint:** `GET /api/branches/{id}`

**Path Parameters:**
- `id` (Long): ID de la sucursal

**Response Success (200 OK):**
```json
{
  "id": 1,
  "name": "Sucursal Centro",
  "franchiseId": 1
}
```

**Response Error (400 Bad Request):**
```json
"Branch not found with id: 999"
```

**Ejemplo cURL:**
```bash
curl http://localhost:8080/api/branches/1
```

---

### 3. Obtener Sucursales por Franquicia

Retorna todas las sucursales de una franquicia específica.

**Endpoint:** `GET /api/branches/franchise/{franchiseId}`

**Path Parameters:**
- `franchiseId` (Long): ID de la franquicia

**Response Success (200 OK):**
```json
[
  {
    "id": 1,
    "name": "Sucursal Centro",
    "franchiseId": 1
  },
  {
    "id": 2,
    "name": "Sucursal Norte",
    "franchiseId": 1
  }
]
```

**Ejemplo cURL:**
```bash
curl http://localhost:8080/api/branches/franchise/1
```

---

### 4. Actualizar Nombre de Sucursal

Actualiza el nombre de una sucursal existente.

**Endpoint:** `PATCH /api/branches/{id}`

**Path Parameters:**
- `id` (Long): ID de la sucursal

**Request Body:**
```json
{
  "name": "Sucursal Centro Premium"
}
```

**Response Success (200 OK):**
```json
{
  "id": 1,
  "name": "Sucursal Centro Premium",
  "franchiseId": 1
}
```

**Ejemplo cURL:**
```bash
curl -X PATCH http://localhost:8080/api/branches/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"Sucursal Centro Premium"}'
```

---

## 📦 Endpoints de Productos

### 1. Crear Producto

Crea un nuevo producto en una sucursal.

**Endpoint:** `POST /api/products`

**Request Body:**
```json
{
  "name": "Big Mac",
  "stock": 50,
  "branchId": 1
}
```

**Validaciones:**
- `name`: Requerido, no puede estar vacío
- `stock`: Requerido, debe ser >= 0
- `branchId`: Requerido, debe existir en el sistema
- Combinación `name + branchId` debe ser única

**Response Success (201 Created):**
```json
{
  "id": 1,
  "name": "Big Mac",
  "stock": 50,
  "branchId": 1
}
```

**Response Error (400 Bad Request):**
```json
"Product with name 'Big Mac' already exists in this branch"
// O
"Branch not found with id: 999"
```

**Ejemplo cURL:**
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{"name":"Big Mac","stock":50,"branchId":1}'
```

---

### 2. Obtener Producto por ID

Retorna los detalles de un producto específico.

**Endpoint:** `GET /api/products/{id}`

**Path Parameters:**
- `id` (Long): ID del producto

**Response Success (200 OK):**
```json
{
  "id": 1,
  "name": "Big Mac",
  "stock": 50,
  "branchId": 1
}
```

**Response Error (400 Bad Request):**
```json
"Product not found with id: 999"
```

**Ejemplo cURL:**
```bash
curl http://localhost:8080/api/products/1
```

---

### 3. Obtener Productos por Sucursal

Retorna todos los productos de una sucursal específica.

**Endpoint:** `GET /api/products/branch/{branchId}`

**Path Parameters:**
- `branchId` (Long): ID de la sucursal

**Response Success (200 OK):**
```json
[
  {
    "id": 1,
    "name": "Big Mac",
    "stock": 50,
    "branchId": 1
  },
  {
    "id": 2,
    "name": "Papas Fritas",
    "stock": 100,
    "branchId": 1
  }
]
```

**Ejemplo cURL:**
```bash
curl http://localhost:8080/api/products/branch/1
```

---

### 4. Actualizar Nombre de Producto

Actualiza el nombre de un producto existente.

**Endpoint:** `PATCH /api/products/{id}/name`

**Path Parameters:**
- `id` (Long): ID del producto

**Request Body:**
```json
{
  "name": "Big Mac Premium"
}
```

**Response Success (200 OK):**
```json
{
  "id": 1,
  "name": "Big Mac Premium",
  "stock": 50,
  "branchId": 1
}
```

**Ejemplo cURL:**
```bash
curl -X PATCH http://localhost:8080/api/products/1/name \
  -H "Content-Type: application/json" \
  -d '{"name":"Big Mac Premium"}'
```

---

### 5. Actualizar Stock de Producto

Actualiza el stock de un producto existente.

**Endpoint:** `PATCH /api/products/{id}/stock`

**Path Parameters:**
- `id` (Long): ID del producto

**Request Body:**
```json
{
  "stock": 150
}
```

**Validaciones:**
- `stock`: Debe ser >= 0

**Response Success (200 OK):**
```json
{
  "id": 1,
  "name": "Big Mac",
  "stock": 150,
  "branchId": 1
}
```

**Ejemplo cURL:**
```bash
curl -X PATCH http://localhost:8080/api/products/1/stock \
  -H "Content-Type: application/json" \
  -d '{"stock":150}'
```

---

### 6. Eliminar Producto

Elimina un producto de una sucursal.

**Endpoint:** `DELETE /api/products/branch/{branchId}/{productId}`

**Path Parameters:**
- `branchId` (Long): ID de la sucursal
- `productId` (Long): ID del producto

**Response Success (204 No Content):**
Sin contenido en el body

**Response Error (400 Bad Request):**
```json
"Product not found"
```

**Ejemplo cURL:**
```bash
curl -X DELETE http://localhost:8080/api/products/branch/1/1
```

---

### 7. Obtener Productos con Mayor Stock por Franquicia ⭐

**Endpoint Especial:** Retorna el producto con mayor stock de cada sucursal dentro de una franquicia.

**Endpoint:** `GET /api/products/franchise/{franchiseId}/max-stock`

**Path Parameters:**
- `franchiseId` (Long): ID de la franquicia

**Descripción:**
Este endpoint ejecuta una consulta que:
1. Agrupa productos por sucursal
2. Encuentra el producto con mayor stock en cada sucursal
3. Retorna información completa de sucursal y producto

**Response Success (200 OK):**
```json
[
  {
    "branchName": "Sucursal Centro",
    "productName": "Papas Fritas",
    "stock": 100,
    "branchId": 1,
    "productId": 2
  },
  {
    "branchName": "Sucursal Norte",
    "productName": "Big Mac",
    "stock": 75,
    "branchId": 2,
    "productId": 5
  }
]
```

**Caso de Empate:**
Si hay múltiples productos con el mismo stock máximo en una sucursal, se retornan todos.

**Ejemplo cURL:**
```bash
curl http://localhost:8080/api/products/franchise/1/max-stock
```

**Query SQL Subyacente:**
```sql
SELECT b.name as branchName, b.id as branchId, 
       p.name as productName, p.id as productId, p.stock as stock
FROM branches b
JOIN products p ON b.id = p.branch_id
WHERE b.franchise_id = :franchiseId
AND p.stock = (
    SELECT MAX(p2.stock) 
    FROM products p2 
    WHERE p2.branch_id = b.id
)
ORDER BY b.name
```

---

## 📊 Códigos de Respuesta HTTP

| Código | Descripción | Cuándo se usa |
|--------|-------------|---------------|
| 200 | OK | GET, PATCH exitosos |
| 201 | Created | POST exitoso |
| 204 | No Content | DELETE exitoso |
| 400 | Bad Request | Validación fallida, entidad no encontrada |
| 500 | Internal Server Error | Error del servidor |

---

## 🔄 Ejemplos de Flujos Completos

### Flujo 1: Crear Franquicia Completa

```bash
# 1. Crear franquicia
curl -X POST http://localhost:8080/api/franchises \
  -H "Content-Type: application/json" \
  -d '{"name":"McDonald'\''s"}'
# Respuesta: {"id":1,"name":"Frisby"}

# 2. Crear sucursales
curl -X POST http://localhost:8080/api/branches \
  -H "Content-Type: application/json" \
  -d '{"name":"Sucursal Centro","franchiseId":1}'
# Respuesta: {"id":1,"name":"Sucursal Centro","franchiseId":1}

curl -X POST http://localhost:8080/api/branches \
  -H "Content-Type: application/json" \
  -d '{"name":"Sucursal Norte","franchiseId":1}'
# Respuesta: {"id":2,"name":"Sucursal Norte","franchiseId":1}

# 3. Crear productos en Sucursal Centro
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{"name":"Big Mac","stock":50,"branchId":1}'

curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{"name":"Papas Fritas","stock":100,"branchId":1}'

# 4. Crear productos en Sucursal Norte
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{"name":"Big Mac","stock":75,"branchId":2}'

# 5. Consultar productos con mayor stock
curl http://localhost:8080/api/products/franchise/1/max-stock
```

---

### Flujo 2: Gestión de Inventario

```bash
# 1. Ver productos de una sucursal
curl http://localhost:8080/api/products/branch/1

# 2. Actualizar stock de un producto
curl -X PATCH http://localhost:8080/api/products/1/stock \
  -H "Content-Type: application/json" \
  -d '{"stock":25}'

# 3. Actualizar nombre de un producto
curl -X PATCH http://localhost:8080/api/products/1/name \
  -H "Content-Type: application/json" \
  -d '{"name":"Big Mac Especial"}'

# 4. Eliminar un producto
curl -X DELETE http://localhost:8080/api/products/branch/1/1

# 5. Verificar eliminación
curl http://localhost:8080/api/products/branch/1
```

---

## 📝 Modelos de Datos

### Franchise
```typescript
{
  id: number,        // Auto-generado
  name: string       // Único, requerido
}
```

### Branch
```typescript
{
  id: number,        // Auto-generado
  name: string,      // Requerido
  franchiseId: number // FK, requerido
}
```

### Product
```typescript
{
  id: number,        // Auto-generado
  name: string,      // Requerido
  stock: number,     // Requerido, >= 0
  branchId: number   // FK, requerido
}
```

### MaxStockProductDTO
```typescript
{
  branchName: string,
  productName: string,
  stock: number,
  branchId: number,
  productId: number
}
```

---

## 🔍 Validaciones y Reglas de Negocio

### Unicidad
- ✅ Nombre de franquicia es único globalmente
- ✅ Nombre de sucursal es único por franquicia
- ✅ Nombre de producto es único por sucursal

### Eliminación en Cascada
- 🗑️ Al eliminar una franquicia → se eliminan todas sus sucursales y productos
- 🗑️ Al eliminar una sucursal → se eliminan todos sus productos

### Validaciones
- ❌ No se puede crear sucursal con franquicia inexistente
- ❌ No se puede crear producto con sucursal inexistente
- ❌ No se puede crear producto con stock negativo

---

## 🎯 Tips de Uso

1. **IDs Auto-incrementales:** No envíes `id` en los POST, se genera automáticamente
2. **Stock mínimo:** El stock puede ser 0 pero no negativo
3. **Búsquedas:** Usa los endpoints de listado para filtrar por padre (ej: productos por sucursal)
4. **Nombres únicos:** Verifica nombres antes de crear para evitar errores 400

---

