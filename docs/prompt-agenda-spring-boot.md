# Prompt - Agenda Spring Boot

Este documento sirve como prompt base para crear un nuevo proyecto de Agenda con Spring Boot, REST y base de datos.

## Prompt sugerido

Quiero que crees un proyecto nuevo de **Agenda Spring Boot** a partir de esta consigna.

### Objetivo general

Implementar una API REST de una agenda que permita gestionar personas, empresas y los contactos de cada empresa.

La aplicación debe:

- almacenar datos de personas;
- almacenar datos de empresas;
- permitir asociar personas ya existentes como contactos de una empresa;
- permitir búsquedas de personas por distintos criterios;
- persistir los datos en base de datos;
- exponer todas las funciones vía REST para probarlas con Postman o Swagger;
- implementar logging;
- manejar excepciones correctamente;
- incluir un DER o representación equivalente del modelo.

### Requerimientos funcionales

La agenda debe permitir:

1. Crear personas.
2. Crear empresas.
3. Asociar una persona existente como contacto de una empresa.
4. Listar personas.
5. Listar empresas.
6. Buscar personas por nombre.
7. Buscar personas por ciudad.
8. Buscar personas por nombre y varias ciudades.

### Reglas de negocio

- Una persona debe tener:
  - `id`
  - `nombre`
  - `apellido`
  - `ciudad`
  - `telefono`
  - `email`
- Una empresa debe tener:
  - `id`
  - `nombre`
  - `ciudad`
  - `cuit`
  - lista de contactos
- Un contacto de empresa es una persona previamente cargada.
- Una empresa puede tener varios contactos.
- No crear una entidad `Contacto` salvo que sea estrictamente necesario.

### Decisiones técnicas obligatorias

- Crear un proyecto nuevo con **Spring Boot 3.x** y **Java 17**.
- Usar arquitectura en capas:
  - `controller`
  - `service`
  - `repository`
  - `entity`
  - `dto`
  - `exception`
- Exponer endpoints REST bajo `/api`.
- Usar **Spring Web**.
- Usar **Spring Data JPA**.
- Usar **PostgreSQL** como base de datos.
- Usar **Swagger/OpenAPI** para documentación y prueba de endpoints.
- Usar **SLF4J/Logback** para logging.
- Implementar manejo global de excepciones con `@ControllerAdvice`.
- Generar respuestas JSON claras para errores.
- Incluir un archivo en `docs` con el DER o una representación textual o Mermaid del modelo.

### Modelado recomendado

Modelar:

- `Persona`
- `Empresa`

Relación recomendada:

- `Empresa` tiene una colección de `Persona` como contactos.
- En base de datos, modelar esta relación como **muchos a muchos** mediante tabla intermedia, por ejemplo `empresa_contactos`.
- En el modelo Java no hace falta crear una entidad `Contacto` si no aporta valor al ejercicio.

### Estructura esperada

- `entity/Persona.java`
- `entity/Empresa.java`
- `repository/PersonaRepository.java`
- `repository/EmpresaRepository.java`
- `service/PersonaService.java`
- `service/EmpresaService.java`
- `controller/PersonaController.java`
- `controller/EmpresaController.java`
- `dto/`
- `exception/`
- `docs/der-agenda.md`
- `docker-compose.yml`
- `src/main/resources/application.yml`
- `README.md`

### Endpoints mínimos esperados

#### Personas

- `POST /api/personas`
- `GET /api/personas`
- `GET /api/personas/buscar-por-nombre?nombre=Juan`
- `GET /api/personas/buscar-por-ciudad?ciudad=Buenos Aires`
- `GET /api/personas/buscar-por-nombre-y-ciudades?nombre=Juan Perez&ciudades=Buenos Aires,Cordoba`

#### Empresas

- `POST /api/empresas`
- `GET /api/empresas`
- `POST /api/empresas/{empresaId}/contactos/{personaId}`

### Requerimientos de implementación

- Separar entidades de request/response DTOs.
- Validar entradas con anotaciones de validación donde tenga sentido.
- Registrar logs informativos en altas, búsquedas, asociaciones y errores.
- Si una persona o empresa no existe, devolver error HTTP adecuado.
- Si se intenta asociar una persona inexistente como contacto, devolver error controlado.
- Si se intenta duplicar un contacto en una empresa, devolver error controlado.
- Documentar brevemente cómo levantar la base y cómo probar la API.

### Dependencias esperadas

Incluir dependencias para:

- `spring-boot-starter-web`
- `spring-boot-starter-data-jpa`
- `spring-boot-starter-validation`
- `postgresql`
- `springdoc-openapi-starter-webmvc-ui`

### Archivos que quiero que generes

1. Proyecto Spring Boot completo.
2. `docker-compose.yml` para levantar PostgreSQL.
3. `application.yml` con la conexión a la base.
4. DER en `docs/der-agenda.md`.
5. `README.md` con instrucciones de ejecución.

### Criterios de calidad

- Código claro y simple.
- Nombres consistentes y fáciles de entender.
- Evitar sobreingeniería.
- Mantener el estilo de una agenda sencilla, pero bien estructurada.
- Priorizar que el proyecto compile y funcione correctamente.

---

## Docker Compose sugerido

```yaml
services:
  postgres:
    image: postgres:16
    container_name: agenda-postgres
    restart: unless-stopped
    environment:
      POSTGRES_DB: agenda_db
      POSTGRES_USER: agenda_user
      POSTGRES_PASSWORD: agenda_pass
    ports:
      - "5432:5432"
    volumes:
      - agenda_postgres_data:/var/lib/postgresql/data

volumes:
  agenda_postgres_data:
```

## Configuración sugerida de base de datos

Archivo: `src/main/resources/application.yml`

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/agenda_db
    username: agenda_user
    password: agenda_pass
    driver-class-name: org.postgresql.Driver

  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
    properties:
      hibernate:
        format_sql: true

server:
  port: 8080

logging:
  level:
    root: INFO
    org.springframework.web: INFO
    com.agenda: DEBUG

springdoc:
  swagger-ui:
    path: /swagger-ui.html
```

## DER sugerido

También podés pedir que genere algo como esto en Mermaid:

```mermaid
erDiagram
    PERSONA {
        INT id PK
        STRING nombre
        STRING apellido
        STRING ciudad
        STRING telefono
        STRING email
    }

    EMPRESA {
        INT id PK
        STRING nombre
        STRING ciudad
        STRING cuit
    }

    EMPRESA_CONTACTOS {
        INT empresa_id FK
        INT persona_id FK
    }

    EMPRESA ||--o{ EMPRESA_CONTACTOS : tiene
    PERSONA ||--o{ EMPRESA_CONTACTOS : pertenece
```

## Nota de modelado

Aunque en la versión por consola la empresa tiene `List<Persona> contactos`, en la versión con base de datos es razonable que la relación se persista con una tabla intermedia. Eso no obliga a crear una clase `Contacto` en Java, salvo que quieras enriquecer la relación con más datos.
