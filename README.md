# 🚀 Franchise API - Backend

## 📌 Descripción

API desarrollada para la gestión de franquicias, sucursales y productos.
Permite realizar operaciones como creación de franquicias, gestión de sucursales, manejo de productos y consulta del producto con mayor stock por sucursal.

Este proyecto fue construido aplicando **programación reactiva** y principios de **Clean Architecture**, priorizando escalabilidad, mantenibilidad y buenas prácticas.

---

## ⚙️ Tecnologías utilizadas

* **Java 17**
* **Spring Boot**
* **Spring WebFlux (Reactive Programming)**
* **MongoDB**
* **Docker & Docker Compose**
* **Maven**
* **JUnit 5**
* **Mockito**
* **Reactor Test (StepVerifier)**

---

## 🧱 Arquitectura

El proyecto sigue una estructura basada en **Clean Architecture**, separando responsabilidades:

```
src/main/java/com/prueba/franchiseapi
│
├── domain          → Modelos de negocio (Franchise, Branch, Product)
├── application     → Casos de uso (lógica de negocio)
├── infrastructure  → Repositorios y configuración (MongoDB)
└── entrypoints     → Controladores REST (API)
```

### 🔹 Beneficios

* Separación clara de responsabilidades
* Bajo acoplamiento
* Alta mantenibilidad
* Facilidad para testing

---

## 🚀 Cómo ejecutar el proyecto

### 🔹 Opción 1: Ejecutar localmente

```bash
./mvnw spring-boot:run
```

---

### 🔹 Opción 2: Ejecutar con Docker

1. Construir el proyecto:

```bash
./mvnw clean package -DskipTests
```

2. Levantar contenedores:

```bash
docker-compose up --build
```

---

## 🐳 Servicios Docker

* **MongoDB** → Puerto `27017`
* **API Backend** → Puerto `8080`

---

## 📡 Endpoints principales

### 🟢 Crear franquicia

**POST** `/franchise`

```json
{
  "name": "Franquicia 1"
}
```

---

### 🟢 Agregar sucursal

**POST** `/franchise/{franchiseId}/branch`

```json
{
  "name": "Sucursal 1"
}
```

---

### 🟢 Agregar producto

**POST** `/franchise/{franchiseId}/branch/{branchName}/product`

```json
{
  "name": "Producto 1",
  "stock": 100
}
```

---

### 🔴 Eliminar producto

**DELETE** `/franchise/{franchiseId}/branch/{branchName}/product/{productName}`

---

### 🔵 Obtener producto con mayor stock

**GET** `/franchise/{franchiseId}/top-stock`

📌 Respuesta esperada:

```
Sucursal: Sucursal 1 -> Producto: Producto 1 (Stock: 100)
```

---

## 🧪 Tests

Para ejecutar los tests:

```bash
./mvnw test
```

### ✔️ Incluye:

* Tests de casos de uso
* Uso de **Mockito** para mocks
* Uso de **StepVerifier** para validar flujos reactivos

---

## 🧠 Manejo reactivo

Se utilizó **Spring WebFlux** para implementar programación reactiva:

* Uso de `Mono` para operaciones asincrónicas
* Flujo no bloqueante
* Mejor uso de recursos bajo carga

---

## 📦 Base de datos

* **MongoDB** como base de datos NoSQL
* Persistencia de documentos embebidos (franquicias con sucursales y productos)

---

## 🧠 Decisiones técnicas

* ✔️ Uso de **WebFlux** para escalabilidad y eficiencia
* ✔️ Aplicación de **Clean Architecture**
* ✔️ Uso de **Docker** para portabilidad
* ✔️ Tests unitarios enfocados en lógica de negocio
* ✔️ Manejo de estructuras anidadas en MongoDB

---

## ⚠️ Consideraciones

* Los nombres de sucursales y productos son sensibles en las rutas (usar encoding si tienen espacios)
* Se recomienda usar herramientas como Postman o Thunder Client para pruebas

---

## 🔗 Proyecto relacionado

Este backend hace parte de una solución fullstack.

---

## 👨‍💻 Autor

Julian Mateo Rudas Bernal
