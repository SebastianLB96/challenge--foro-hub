# SupportHub Helpdesk (Spring Boot API)

Este proyecto es una adaptación del reto **Foro Hub** orientado ahora a un **sistema de tickets de soporte**.

## Funcionalidades
- CRUD de **tickets** (crear, listar, ver, actualizar, eliminar/cerrar).
- CRUD básico de **comentarios** por ticket.
- Gestión de **usuarios** con roles (ROLE_ADMIN, ROLE_MOD, ROLE_USER).
- **Autenticación** con JWT y autorización con Spring Security.
- Persistencia con **Spring Data JPA** y **Flyway** para migraciones.
- Validaciones con `jakarta.validation` y manejo centralizado de errores.

## Endpoints principales
- `POST /login` → obtiene JWT.
- `POST /usuarios` → registra usuario.
- `GET /tickets` / `POST /tickets` / `GET /tickets/{id}` / `PUT /tickets/{id}` / `DELETE /tickets/{id}`
- `GET /comentarios` / `POST /comentarios` ...

> Nota: Cambiamos nombres de paquetes a `com.supporthub.helpdesk.api` y las entidades/DTOs:
> `Topico→Ticket`, `Respuesta→Comentario`, `Curso→Categoria`.

## Configuración
- Base de datos MySQL (puedes ajustar en `application.properties`):
  ```properties
  spring.datasource.url=jdbc:mysql://localhost:3306/support_hub_api
  spring.datasource.username=Alura
  spring.datasource.password=challenge
  ```

- Variable de entorno `JWT_SECRET` para firmar tokens.

## Compilación y ejecución
```bash
cd api
./mvnw spring-boot:run
```
