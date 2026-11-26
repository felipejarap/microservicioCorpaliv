# AlbaLab API — Microservicio Backend (Spring Boot + MySQL)

Microservicio REST desarrollado en **Java y Spring Boot** que provee la persistencia en base de datos relacional (**MySQL**) y la gestión de mensajes de contacto para la aplicación móvil Android **AppCorpaliv** (Proyecto de Inclusión Laboral).

---

## Arquitectura y Stack Tecnológico

* **Framework:** Spring Boot (Spring Web, Spring Data JPA)
* **Base de Datos:** MySQL (`albalab_db`)
* **Migraciones de Esquema:** Flyway (`spring.flyway.enabled=true`)
* **Serialización:** Jackson (JSON)
* **Puerto por defecto:** `8080`

---

## Requisitos Previos

1. **JDK 17** o superior instalado.
2. **MySQL Server** activo en `localhost:3306` (XAMPP, Laragon o servicio local).
3. **Maven** (o wrapper `./mvnw` incluido en el proyecto).

---

## Configuración de Base de Datos y Entorno

El archivo `src/main/resources/application.properties` viene preconfigurado para crear automáticamente la base de datos `albalab_db` y ejecutar las migraciones de Flyway al iniciar:

```properties
spring.application.name=albaLab
server.port=8080
server.address=0.0.0.0

spring.datasource.url=jdbc:mysql://localhost:3306/albalab_db?createDatabaseIfNotExist=true&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.flyway.enabled=true