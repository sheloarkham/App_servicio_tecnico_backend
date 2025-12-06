# 🖥️ Backend - App Servicio Técnico PS4/PS5

Microservicio REST desarrollado con **Spring Boot** para gestionar solicitudes de soporte técnico de consolas PlayStation.

---

## 📦 Tecnologías

- **Java 21**
- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **H2 Database** (desarrollo)
- **Maven**
- **Swagger/OpenAPI** (documentación)

---

## 🚀 Cómo ejecutar

### Requisitos previos
- Java 21 instalado
- Maven (incluido con wrapper `mvnw`)

### Ejecutar con Maven Wrapper (Windows)
```powershell
.\mvnw.cmd spring-boot:run
```

### Ejecutar con Maven Wrapper (Linux/Mac)
```bash
./mvnw spring-boot:run
```

### Ejecutar desde IDE
1. Abrir el proyecto en IntelliJ IDEA o VS Code
2. Ejecutar la clase `BackendApplication.java`

---

## 🌐 Endpoints disponibles

### Base URL: `http://localhost:8080/api/solicitudes`

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/solicitudes` | Obtener todas las solicitudes |
| GET | `/api/solicitudes/{id}` | Obtener solicitud por ID |
| POST | `/api/solicitudes` | Crear nueva solicitud |
| PUT | `/api/solicitudes/{id}` | Actualizar solicitud |
| DELETE | `/api/solicitudes/{id}` | Eliminar solicitud |
| GET | `/api/solicitudes/estado/{estado}` | Filtrar por estado |
| GET | `/api/solicitudes/buscar?titulo=xxx` | Buscar por título |

---

## 📄 Documentación Swagger

Una vez ejecutada la aplicación, accede a:

- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **API Docs JSON**: http://localhost:8080/v3/api-docs

---

## 🗄️ Base de datos

### H2 Console (desarrollo)

- **URL**: http://localhost:8080/h2-console
- **JDBC URL**: `jdbc:h2:mem:solicitudesdb`
- **Usuario**: `sa`
- **Contraseña**: *(vacío)*

---

## 📝 Ejemplo de solicitud

### POST `/api/solicitudes`

```json
{
  "titulo": "Diagnóstico PS5",
  "descripcion": "Consola no enciende, revisar fuente de alimentación",
  "estado": "PENDIENTE"
}
```

### Respuesta

```json
{
  "id": 1,
  "titulo": "Diagnóstico PS5",
  "descripcion": "Consola no enciende, revisar fuente de alimentación",
  "estado": "PENDIENTE",
  "fechaCreacion": "2025-12-06T17:30:00",
  "fechaActualizacion": "2025-12-06T17:30:00"
}
```

---

## 🛠️ Estados válidos

- `PENDIENTE`
- `EN_PROCESO`
- `COMPLETADO`
- `CANCELADO`

---

## 👨‍💻 Desarrollo

### Estructura del proyecto

```
src/main/java/com/appserviciotecnico/backend/
├── config/          # Configuraciones (Swagger, etc.)
├── controller/      # Controladores REST
├── entity/          # Entidades JPA
├── repository/      # Repositorios (acceso a datos)
├── service/         # Lógica de negocio
└── BackendApplication.java  # Clase principal
```

### Compilar el proyecto

```powershell
.\mvnw.cmd clean package
```

---

## 📌 Notas

- Base de datos H2 en memoria (se reinicia al detener la app)
- Para producción, cambiar a MySQL/PostgreSQL
- CORS habilitado para peticiones desde Android

---

## 🔗 Repositorio

GitHub: https://github.com/sheloarkham/App_servicio_tecnico_backend

---

**Desarrollado para HU12 - Evaluación 3 - Desarrollo de Aplicaciones Móviles**

