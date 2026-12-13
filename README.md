# 📦 API REST - Gestión de Inventario y Reservas

Backend desarrollado bajo **arquitectura en capas** con autenticación y autorización mediante **JWT**.

## 🎯 Descripción
API RESTful para gestionar el inventario de productos y las reservas de los mismos. Permite consultar, crear, actualizar y eliminar productos, así como crear reservas y cambiar su estado. Incluye control de stock, validación de datos y manejo global de excepciones.

## 🛠 Stack tecnológico
| Capa | Tecnología |
|------|------------|
| Lenguaje | Java 21 |
| Framework | Spring Boot 4.0.0 |
| Web | Spring Web MVC |
| Persistencia | Spring Data JPA + PostgreSQL |
| Seguridad | Spring Security + JWT |
| Validación | Jakarta Bean Validation |
| Utilidades | Lombok |
| Build | Apache Maven |
| Documentación/Pruebas | Postman |
| Control de versiones | Git / GitHub (ramas) |

## 🏗 Arquitectura
Se siguió una arquitectura en capas para separar responsabilidades:

```
controller  → expone los endpoints REST y usa DTOs
service     → lógica de negocio y transacciones
repository  → acceso a datos con Spring Data JPA
entity      → modelo de persistencia (JPA)
dto         → objetos de transferencia de datos (desacoplan la API de la BD)
exception   → manejo global de excepciones (Respuesta de error consistente)
security    → filtro JWT, configuración de Spring Security y autenticación
```

## 🔐 Seguridad (JWT)
Los endpoints están protegidos. El flujo de autenticación es:

1. `POST /api/auth/login` con credenciales → devuelve un **token JWT**.
2. En peticiones posteriores, enviar el token en la cabecera:
   ```
   Authorization: Bearer <token>
   ```

Credenciales de prueba (usuarios en memoria):
| Usuario | Contraseña | Rol |
|---------|------------|-----|
| admin | admin123 | ADMIN |
| user | user123 | USER |

- **ADMIN**: puede crear, editar y eliminar productos, y cambiar el estado de las reservas.
- **USER**: puede consultar productos y crear reservas.

## 📋 Endpoints

### Autenticación
| Método | Endpoint | Descripción | Acceso |
|--------|----------|-------------|--------|
| POST | `/api/auth/login` | Autenticación y obtención de JWT | Público |

### Productos
| Método | Endpoint | Descripción | Acceso |
|--------|----------|-------------|--------|
| GET | `/api/productos` | Listar todos los productos | ADMIN / USER |
| GET | `/api/productos/{id}` | Obtener un producto por ID | ADMIN / USER |
| POST | `/api/productos` | Crear producto | ADMIN |
| PUT | `/api/productos/{id}` | Actualizar producto | ADMIN |
| DELETE | `/api/productos/{id}` | Eliminar producto | ADMIN |

### Reservas
| Método | Endpoint | Descripción | Acceso |
|--------|----------|-------------|--------|
| GET | `/api/reservas` | Listar todas las reservas | ADMIN / USER |
| GET | `/api/reservas/{id}` | Obtener una reserva por ID | ADMIN / USER |
| POST | `/api/reservas` | Crear reserva (descuenta stock) | ADMIN / USER |
| PUT | `/api/reservas/{id}/estado?estado=CONFIRMADA` | Cambiar estado de reserva | ADMIN |

## ▶️ Cómo ejecutar el proyecto

### Requisitos
- Java 21
- Apache Maven
- PostgreSQL

### Pasos
1. Clonar el repositorio:
   ```bash
   git clone <url-del-repositorio>
   cd inventario-reservas
   ```
2. Crear la base de datos en PostgreSQL:
   ```sql
   CREATE DATABASE inventario_reservas;
   ```
3. Configurar las credenciales de la BD en `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/inventario_reservas
   spring.datasource.username=postgres
   spring.datasource.password=tu_password
   ```
4. Ejecutar la aplicación:
   ```bash
   ./mvnw spring-boot:run
   ```
5. La API quedará disponible en: `http://localhost:8081`

## 🧪 Pruebas
Los endpoints fueron probados con **Postman**, verificando:
- Autenticación y generación de token JWT.
- CRUD de productos y reservas.
- Validación de datos (Bean Validation) y respuestas de error.
- Control de stock al crear reservas.
- Autorización por rol (ADMIN vs USER).

## 📂 Gestión de código fuente
El código se gestionó mediante **ramas en GitHub**, siguiendo un flujo de desarrollo donde cada funcionalidad se desarrolla en su propia rama y se fusiona a `main` tras revisión.

## ✍️ Autor
Desarrollado como proyecto de portafolio para CV.