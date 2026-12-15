# BomStart · Unidad 2 · Spring Boot (ejemplo del docente)

Sistema de ventas **BomStart** como aplicación web MVC: **Spring Boot 4.1**, **Thymeleaf**, **Bootstrap 5** y **MySQL**. El acceso a datos sigue el **patrón DAO** con dos implementaciones intercambiables: **JDBC** (`JdbcTemplate`, SQL escrito a mano) y **ORM** (JPA/Hibernate con Spring Data).

Estado en S6: landing con Bootstrap, listado de productos desde la base de datos y ruta de verificación. El CRUD llega en S7.

## Requisitos

- JDK 17 o superior (IntelliJ IDEA lo descarga si no lo tienes).
- IntelliJ IDEA (licencia educativa con el correo de la UPeU).
- Laragon con MySQL encendido, para el perfil `dev`.

## Cómo ejecutarlo

1. Abre la carpeta `u2-bomstart-spring` en IntelliJ IDEA (**File → Open**). IntelliJ reconoce el `pom.xml` y descarga las dependencias.
2. En Laragon, crea la base de datos vacía `bomstart` (HeidiSQL o `CREATE DATABASE bomstart;`).
3. Ejecuta `BomstartApplication` (botón ▶).
4. Abre:
    - `http://localhost:8080/estado`: verificación de la conexión.
    - `http://localhost:8080/`: landing.
    - `http://localhost:8080/productos`: listado.

Hibernate crea la tabla `productos` a partir de la entidad y carga `import.sql` en cada arranque (`ddl-auto=create`).

## Ambientes (perfiles)

| Perfil | Base de datos | Cuándo usarlo |
|---|---|---|
| `dev` (por defecto) | MySQL de Laragon (`application-dev.properties`) | En tu equipo, con Laragon. |
| `demo` | H2 en memoria (`application-demo.properties`) | Laboratorio sin MySQL, pruebas. Los datos se pierden al detener. |

Para cambiar de perfil, edita `spring.profiles.active` en `application.properties`.

## DAO: JDBC u ORM

Cambia una sola línea en `application.properties` y vuelve a arrancar:

```properties
bomstart.persistencia=jpa    # ProductoDaoJpa  → Spring Data JPA (Hibernate genera el SQL)
bomstart.persistencia=jdbc   # ProductoDaoJdbc → JdbcTemplate (SQL escrito a mano)
```

Con `spring.jpa.show-sql=true` verás en la consola el SQL que genera Hibernate; compáralo con el que está escrito en `ProductoDaoJdbc`.

## Estructura

```text
src/main/java/com/upeu/bomstart/
├── BomstartApplication.java       arranque
├── models/Producto.java           entidad JPA (Lombok)
├── dao/
│   ├── ProductoDao.java           contrato de acceso a datos
│   ├── ProductoDaoJdbc.java       implementación JDBC (JdbcTemplate + RowMapper)
│   └── ProductoDaoJpa.java        implementación ORM (usa ProductoRepository)
├── repository/ProductoRepository.java   Spring Data JPA (consultas derivadas)
├── services/ProductoService*.java       reglas de negocio
└── controller/
    ├── HomeController.java        GET /  y  GET /estado
    └── ProductoController.java    GET /productos
src/main/resources/
├── application*.properties        configuración por ambientes
├── import.sql                     datos de prueba
├── templates/fragments/layout.html  plantillas reutilizables (head, navbar, footer)
├── templates/index.html           landing con Bootstrap
├── templates/productos/listar.html  listado
└── static/css/app.css, static/img/
```

## Pruebas

`ProductoDaoJpaTests` y `ProductoDaoJdbcTests` arrancan la aplicación con el perfil `demo` (no necesitan MySQL) y comprueban que las dos implementaciones del DAO devuelven lo mismo. En IntelliJ: clic derecho sobre `src/test/java` → **Run 'All Tests'**.
