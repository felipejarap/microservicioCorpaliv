# Microservicio Backend - AppCORPALIV (Grupo 11)

Servicio REST desarrollado en Java con Spring Boot para la gestión CRUD de contactos y atenciones de la aplicación móvil **AppCORPALIV**.

## 1. Integrantes
- **FELIPE ESTEBAN JARA PIZARRO**
- **MARIA ALEJANDRA RUIZ PIMENTE**

## 2. Tecnologías Utilizadas
- **Java / Spring Boot** (Spring Web, Spring Data JPA)
- **Base de Datos:** MySQL / H2
- **Puerto por defecto:** `8080`

## 3. Endpoints Disponibles
- **Base URL local:** `http://localhost:8080`
- **Base URL desde Emulador Android:** `http://10.0.2.2:8080`

| Método | Endpoint | Descripción |
| :--- | :--- | :--- |
| `GET` | `/api/contactos` | Lista todos los contactos registrados |
| `GET` | `/api/contactos/{id}` | Obtiene el detalle de un contacto por su ID |
| `POST` | `/api/contactos` | Crea un nuevo contacto |
| `PUT` | `/api/contactos/{id}` | Actualiza los datos de un contacto existente |
| `DELETE` | `/api/contactos/{id}` | Elimina un contacto por su ID |

## 4. Pasos para Ejecutar el Microservicio
1. Clonar el repositorio e importar el proyecto Maven/Gradle en IntelliJ IDEA o VS Code.
2. Verificar la configuración de conexión a la base de datos en `src/main/resources/application.properties`.
3. Ejecutar la clase principal de Spring Boot (`*Application.java`) y confirmar en consola que el servidor inició en el puerto `8080`.
4. (Opcional para pruebas en dispositivo físico Android por USB): Ejecutar `adb reverse tcp:8080 tcp:8080`.