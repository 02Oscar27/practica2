# Sistema de Parqueadero

Proyecto desarrollado para el parcial de Programación Web.

## Descripción

Aplicación web para gestionar entradas y salidas de vehículos en un parqueadero.

## Tecnologías

- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- MySQL
- Thymeleaf
- Swagger

## Roles

- ADMINISTRADOR: puede crear, editar, eliminar y visualizar registros.
- ACOMODADOR: puede visualizar y actualizar ubicaciones.
- CLIENTE: solo puede visualizar información.

## Usuarios de prueba

| Usuario | Contraseña | Rol |
|---|---|---|
| admin | admin123 | ADMINISTRADOR |
| acomodador | acomodador123 | ACOMODADOR |
| cliente | cliente123 | CLIENTE |

## Base de datos

Ejecutar el script ubicado en:

scripts/sistema_parqueadero.sql

## Swagger

Ruta:

http://localhost:8080/swagger-ui/index.html

## Pruebas principales

- GET /api/registros
- POST /api/registros
- PUT /api/registros/{id}
- PATCH /api/registros/{id}/ubicacion
- DELETE /api/registros/{id}