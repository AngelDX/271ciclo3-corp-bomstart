# BomStart · Unidad 2 · Spring Boot (ejemplo del docente)

Sistema de ventas **BomStart** como aplicación web MVC: **Spring Boot 4.1**, **Thymeleaf**, **Bootstrap 5** y **MySQL**. El acceso a datos sigue el **patrón DAO** con dos implementaciones intercambiables: **JDBC** (`JdbcTemplate`, SQL escrito a mano) y **ORM** (JPA/Hibernate con Spring Data).

| Sesión | Qué se agregó |
|---|---|
| S6 | Landing con Bootstrap, listado de productos desde la base de datos y ruta `/estado`. |
| S7 | CRUD completo de productos (registrar, editar, eliminar) con el DAO en JDBC y JPA, mensajes flash, confirmación con modal y regla de código único. |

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
    - `http://localhost:8080/productos`: listado y CRUD (Nuevo, Editar, Eliminar).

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
├── services/
│   ├── ProductoService*.java      reglas de negocio
│   └── *Exception.java            ReglaNegocio y RecursoNoEncontrado
└── controller/
    ├── HomeController.java        GET /  y  GET /estado
    └── ProductoController.java    CRUD: /productos, /nuevo, /{id}/editar, /guardar, /{id}/eliminar
src/main/resources/
├── application*.properties        configuración por ambientes
├── import.sql                     datos de prueba
├── templates/fragments/layout.html  plantillas reutilizables (head, navbar, alertas, footer)
├── templates/index.html           landing con Bootstrap
├── templates/productos/listar.html      listado + modal de eliminación
├── templates/productos/formulario.html  registrar y editar (th:object, th:field)
└── static/css/app.css, static/js/confirmar.js, static/img/
```

## Pruebas

`ProductoServiceContrato` reúne las pruebas que debe cumplir cualquier implementación del DAO (listar, contar, registrar, código repetido, editar, eliminar, no encontrado). `ProductoDaoJpaTests` y `ProductoDaoJdbcTests` las heredan, arrancan la aplicación con el perfil `demo` (no necesitan MySQL) y solo cambian `bomstart.persistencia`. Cada prueba hace rollback al terminar. En IntelliJ: clic derecho sobre `src/test/java` → **Run 'All Tests'**.
