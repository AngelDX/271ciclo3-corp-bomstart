# Lenguaje de Programación I 2027-1

Construye, por incrementos, un **sistema web MVC empresarial**: primero la interfaz interactiva en el navegador, solo con HTML, CSS y JavaScript nativos; luego la aplicación MVC en el servidor con **Spring Boot**, **Bootstrap** y el patrón **DAO con JDBC y ORM (JPA)**, conectada a la base de datos de BD1, y una mirada a **otros frameworks MVC** (Laravel con TALL stack por defecto); al final, el control de acceso, las pruebas y la sustentación. El caso del docente es **BomStart**, el sistema de ventas de una bodega; cada equipo trabaja su propio dominio del proyecto integrador.

**Repositorio:** [upeu271/271ciclo3-corp-bomstart](https://github.com/upeu271/271ciclo3-corp-bomstart)

[🧩 Laboratorios interactivos](interactivo/index.html){ .md-button .md-button--primary target=_blank } [📦 Código de ejemplo de la Unidad 1](https://github.com/upeu271/271ciclo3-corp-bomstart/tree/main/lp1/u1-bomstart-web){ .md-button target=_blank }

## Producto del curso

Producto del curso = Producto U3:

```text
Sistema Web MVC Empresarial: aplicación web monolítica con persistencia mediante DAO y conexión
nativa, CRUD, objetos relacionados, operación cabecera–detalle, consultas, reportes y control de
acceso; con ORM opcional.
```

Resultado esperado del curso: al finalizar el curso, el estudiante desarrolla un sistema web MVC empresarial, integrando interfaces web, formularios, persistencia mediante DAO y conexión nativa, CRUD, objetos relacionados, operaciones cabecera–detalle, consultas, reportes, control de acceso, validaciones, manejo de errores, pruebas funcionales y sustentación técnica; pudiendo utilizar un ORM de manera opcional.

## Contenido

### U1: Fundamentos del Desarrollo Web

Producto U1: Página web interactiva: landing page responsive y formularios, con HTML, CSS y JavaScript nativos. Se evalúa con un examen práctico individual (mockup → landing en 2 h 30 min) y un Quizizz.

Resultado esperado U1: construye interfaces web interactivas mediante arquitectura web, HTML semántico, CSS responsive mobile first, formularios, JavaScript, DOM, eventos y validación del lado del cliente.

| Sesión | Tema (sílabo) | Módulo que se toca | Trabajo principal |
|---|---|---|---|
| [S1](sesiones/S01_Arquitectura_Web_HTTP.md) | Arquitectura web, HTTP y estructura de aplicaciones cliente-servidor | Proyecto web, entidad principal | Flujo request-response con DevTools; estructura del proyecto; la entidad de POO como recurso JSON. |
| [S2](sesiones/S02_Landing_HTML_CSS_Responsive.md) | Interfaces web con HTML y CSS nativo | Landing page, entidad de clasificación | Del mockup a la landing: HTML semántico, mobile first, media queries, pseudoclases, animaciones y filtros; relación producto–categoría. |
| [S3](sesiones/S03_JavaScript_DOM_Eventos.md) | Interactividad web con JavaScript, DOM, eventos y validación de formularios | Productos, menú | Tabla generada desde los datos, filtros con eventos, delegación, menú hamburguesa y validación en vivo. |
| [S4](sesiones/S04_Formularios_Procesamiento_Datos.md) | Formularios, procesamiento de datos e interacción web | Productos, categorías, inicio | Registro y edición con `FormData`, reglas de negocio, estados de carga y error, resúmenes. |
| [S5](sesiones/S05_Evaluacion_Unidad_1.md) | Evaluación de la Unidad I | Producto U1 | Quizizz de HTML, CSS y JS, y examen práctico: mockup → landing page en 2 h 30 min. |

### U2: Desarrollo de Aplicaciones Web MVC

Producto U2: Aplicación Web MVC con persistencia mediante DAO (JDBC y ORM), CRUD validado, objetos relacionados, una operación del dominio con cabecera–detalle, consultas y reportes. Se evalúa con un examen práctico individual de 3 horas: el CRUD de una tabla distinta para cada estudiante, en Spring Boot y en el framework MVC de S11 (Laravel por defecto).

Resultado esperado U2: desarrolla una aplicación web MVC empresarial aplicando estructura por capas, JDBC, DAO, CRUD, validaciones, manejo de errores, presentación web, objetos relacionados, operaciones del dominio con cabecera–detalle, consultas y reportes.

!!! info "En preparación"
    S6 y S7 están listas. Las siguientes guías siguen con **Spring Boot + Thymeleaf + Bootstrap + DAO (JDBC y JPA) + MySQL** en detalle; al cierre de la unidad, **otros frameworks MVC y stacks** a elección del docente; por defecto, el mismo CRUD con **Laravel y el TALL stack** (Tailwind CSS, Alpine.js, Laravel, Livewire).

| Sesión | Tema (sílabo) | Módulo que se toca | Trabajo principal |
|---|---|---|---|
| [S6](sesiones/S06_Frameworks_Bootstrap_Spring_Boot.md) | Arquitectura de aplicaciones Web MVC y acceso inicial a datos | Landing Bootstrap, proyecto Spring Boot | Frameworks CSS, frontend y backend; landing con Bootstrap; proyecto por capas, perfiles, DAO con JDBC y JPA, `/estado` y primer listado. |
| [S7](sesiones/S07_CRUD_DAO_Spring_Boot.md) | Modelo, DAO y CRUD Web MVC | Productos | CRUD completo con el DAO en JDBC y JPA, formulario Thymeleaf, PRG, mensajes flash y pruebas de contrato. |
| S8 | Validación, manejo de errores y presentación del CRUD MVC | Productos | Validación en el servidor, errores controlados, layout reutilizable. |
| S9 | Gestión de objetos relacionados en aplicaciones MVC | Categorías | Asociación, selección en formularios y reglas de asociación. |
| S10 | Operaciones del dominio con cabecera–detalle, consultas y reportes | Ventas, reportes | Venta con detalle, cálculos, existencias y registro atómico; reporte de ventas con filtros y totales. |
| S11 | Otros frameworks MVC y stacks para aplicaciones web | Otro framework | Arquitectura MVC en otros frameworks y stacks (Laravel TALL, Django, ASP.NET Core MVC, Rails, Express); el docente elige cuál desarrolla. Por defecto: el CRUD de BomStart con Laravel, Tailwind y Livewire. |
| S12 | Evaluación de la Unidad II | Producto U2 | Examen práctico de 3 horas: CRUD de una tabla asignada, en Spring Boot y en el framework de S11 (Laravel por defecto). |

### U3: Proyecto Integrador Web MVC

Producto U3: Sistema Web MVC Empresarial.

Resultado esperado U3: integra autenticación, autorización, sesiones, módulos funcionales, pruebas, correcciones y sustentación técnica para consolidar un sistema web MVC empresarial alineado al proyecto integrador del ciclo.

| Sesión | Tema (sílabo) | Módulo que se toca | Trabajo principal |
|---|---|---|---|
| S13 | Autenticación, autorización y gestión de sesiones | Seguridad | Usuarios, hash de contraseñas, roles y rutas protegidas. |
| S14 | Integración, pruebas y refinamiento del sistema | Todo el sistema | Pruebas de flujos completos, incidencias y correcciones. |
| S15 | Evaluación de la Unidad III | Producto U3 | Evaluación teórico-práctica y sustentación. |
| S16 | Continuación de la evaluación de la Unidad III | Producto U3 | Evaluación final individual y sustentaciones pendientes. |

## Arquitectura

```mermaid
flowchart TB
    U["Usuario"] --> N["Navegador<br/>HTML + CSS + JavaScript nativos (U1)"]
    N -->|"HTTP"| C["Controladores Spring MVC (U2)"]
    C --> S["Servicios: reglas de negocio"]
    S --> D{{"DAO"}}
    D --> J["JDBC: JdbcTemplate"]
    D --> O["ORM: JPA / Hibernate"]
    J --> B[("MySQL<br/>(modelo de BD1)")]
    O --> B
    C --> V["Vistas Thymeleaf + Bootstrap<br/>con plantillas reutilizables"]
    V --> N
    SEC["Sesiones, roles y rutas protegidas (U3)"] -.-> C
```

## Enlaces

- [Sílabo 2026-2](silabo_lp1_2026_2.md)
- [Guía del Proyecto Integrador](../proyecto-integrador/index.md)
- [Producto de la Unidad 1 de LP1](../proyecto-integrador/u1/lp1-producto.md)
- [Laboratorios interactivos](interactivo/index.html){ target=_blank }
