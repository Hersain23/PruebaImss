Esta API permite la gestión de activos, proporcionando puntos de acceso para listar y realizar operaciones sobre los mismos.

## Configuración del Proyecto

- **Nombre:** control-activos
- **Puerto:** 8989
- **Context Path:** `/api`
- **Base URL:** `http://localhost:8989/api`

## Endpoints Disponibles

La API expone los siguientes endpoints:

### 1. Listar todos los activos
Obtiene una lista completa de todos los activos registrados en la base de datos.

- **URL:** `/activos`
- **Método:** `GET`
- **Respuesta Exitosa:** `200 OK` con un JSON que contiene la lista de activos.

**Ejemplo de uso:**
`GET http://localhost:8989/api/activos`

### 2. (Pendiente) Crear nuevo activo
*Nota: Este endpoint está en desarrollo.*

- **URL:** `/activos`
- **Método:** `POST`
- **Descripción:** Permite registrar un nuevo activo en el sistema.

---

## Tecnologías Utilizadas
- Spring Boot
- Spring Data JPA
- MariaDB
- Java 17+

## Instalación y Ejecución
1. Asegúrate de tener configurada la base de datos MariaDB.
2. Configura las credenciales en `src/main/resources/application.properties`.
3. Ejecuta el proyecto mediante Maven:
   ```bash
   mvn spring-boot:run