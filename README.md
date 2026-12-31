# Clinicflow Backend

Proyecto Mediapp, evaluación final Java Full Stack, **Tipo A (Signos Vitales)**.
API REST con Spring Boot 3.2, Java 17 o superior, PostgreSQL y JWT.

## Desarrollo de la evaluación

- Entidad `Signos` con relación `@ManyToOne` hacia `Patient`.
- CRUD en `/signos`, permitido solo para el rol `ADMIN` (los demás reciben 403).
- `POST /patients` devuelve el paciente creado, para seleccionarlo en el autocomplete.

## Ejecución

1. Crear en PostgreSQL la base de datos `system_hospital`.
2. Copiar `.env.example` como `.env` y completar al menos `DB_PASSWORD` (usuario `postgres`) y `JWT_SECRET`.
3. Ejecutar desde esta carpeta `./mvnw spring-boot:run` (en Windows, `mvnw.cmd spring-boot:run`). Las tablas se crean al iniciar.
4. Cargar los datos: `scripts.sql` si la base es nueva, o `scripts-signos.sql` si ya tenía usuarios y menús.

La API queda en `http://localhost:8080`.

## Usuarios de prueba

| Usuario | Clave | Roles |
|---|---|---|
| mitotest21@gmail.com | 123 | ADMIN, DBA |
| mitocode21@gmail.com | 123 | USER (sin acceso a Signos Vitales) |
