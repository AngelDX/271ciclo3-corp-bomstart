# S5 - Evaluación de la Unidad I

[🧩 Repasar con el laboratorio interactivo de S5](../interactivo/s05/index.html){ .md-button .md-button--primary target=_blank }

## 1. Propósito de la evaluación

Esta sesión no enseña contenido nuevo: cierra la Unidad I de **Lenguaje de Programación I**. El sílabo (sesión 5) define dos actividades:

1. Resolver la evaluación teórico-práctica de los temas de la Unidad I (sesiones S1-S4).
2. Presentar y sustentar la Página web interactiva con plantillas y formularios.

## 2. Producto evaluado

Del sílabo, el producto de la Unidad I es:

> Página web interactiva con estructura cliente-servidor, plantillas reutilizables, formularios, validaciones e interacción con JavaScript.

El producto completo vive en [`lp1-producto.md`](../../proyecto-integrador/u1/lp1-producto.md).

### Lo que acumulaste sesión por sesión

**Tabla 1. De la sesión al producto evaluado**

| Sesión | Qué produjiste en tu proyecto | Dónde queda en el producto |
|---|---|---|
| S1 | Estructura del proyecto web servida por HTTP y la entidad principal de POO como recurso JSON. | `index.html`, `data/<entidad>.json`; análisis request-response. |
| S2 | Vistas responsive con HTML semántico y Bootstrap, plantillas reutilizables y entidad de clasificación relacionada. | `partials/`, `js/plantillas.js`, `css/app.css`, vista de la entidad de clasificación. |
| S3 | Vista generada desde los datos, filtros con eventos, delegación y validación en vivo con selección del objeto relacionado. | `js/<entidad>.js`, `js/validaciones.js`. |
| S4 | Registro, edición y eliminación procesados, reglas de negocio y de asociación, estados de la interfaz y resúmenes. | `js/api.js`, `js/ui.js`, indicadores en `index.html`. |

## 3. Evaluación teórico-práctica (S1-S4)

El docente puede tomarla escrita, oral o mixta.

**Tabla 2. Temario**

| Sesión | Tema | Qué puede evaluar el docente |
|---|---|---|
| S1 | Arquitectura web, HTTP y estructura de aplicaciones cliente-servidor. | Flujo request-response, métodos y códigos de estado, partes de una URL, HTTP sin estado, por qué `fetch` falla con `file://`. |
| S2 | Interfaces web con HTML, CSS y plantillas reutilizables. | Etiquetas semánticas, selectores, modelo de caja, Flexbox, rejilla de Bootstrap por puntos de quiebre, plantillas y relación entre entidades. |
| S3 | Interactividad web con JavaScript, DOM, eventos y validación de formularios. | Seleccionar y modificar el DOM, generar vistas con `map`, eventos `input`/`change`/`click`, propagación y delegación, `validity` y reglas propias. |
| S4 | Formularios, procesamiento de datos e interacción web. | `preventDefault`, `FormData` y conversión de tipos, GET vs POST vs `fetch`, estados de carga y error, cálculos con `reduce`. |

Preguntas de referencia:

1. Desde que escribes `https://bomstart.pe/productos` hasta que ves la tabla, ¿qué peticiones ocurren y qué responde cada una? (S1, paso 3.2)
2. Pides `GET /productos/99` y ese producto no existe. ¿Qué código de estado corresponde y por qué no es `500`? (S1, paso 3.5)
3. Con `col-12 col-md-6 col-lg-3`, ¿cuántas tarjetas por fila se ven en 375, 820 y 1280 px? (S2, paso 3.6)
4. Si se agrega "Ventas" al menú, ¿qué archivo cambias y qué código lo inserta en cada página? (S2, pasos 3.3 y 3.4)
5. Explica cómo `filaHTML` y `pintar` generan la tabla, y por qué se escapa el texto. (S3, paso 3.3)
6. ¿Por qué los botones de la tabla siguen funcionando después de filtrar? (S3, paso 3.5)
7. ¿Qué devuelve `new FormData(form)` para un checkbox sin marcar y para un campo numérico? (S4, paso 3.2)
8. ¿Qué evita deshabilitar el botón Guardar mientras se espera la respuesta? (S4, paso 3.3)

## 4. Sustentación

**Tabla 3. Distribución de tiempo por integrante**

| Momento | Tiempo | Propósito |
|---|---:|---|
| Presentación técnica | 8 min | Explicar el producto, las decisiones y su evolución. |
| Demo técnica | 5 min | Ejecutar en vivo, con un caso de éxito y uno de error. |
| Preguntas individuales | 5 min | Verificar dominio y aporte propio (Tabla 2). |

**Tabla 4. Entregables obligatorios**

| Entregable | Evidencia mínima | Criterio de aceptación |
|---|---|---|
| Producto de unidad | `lp1-producto.md` adaptado al dominio del equipo | Coherente con el sílabo y con lo ejecutable. |
| Repositorio y documentación | Topics académicos y documentación publicada | Reproducible por otra persona. |
| Sustentación individual | Video pitch (1-3 min) y defensa | Autoría demostrada. |

Criterios mínimos de aceptación:

- El proyecto se ejecuta con Live Server (o equivalente) desde un clon limpio del repositorio, siguiendo su `README.md`.
- La demo muestra un registro válido y al menos un error controlado (dato inválido, código repetido o eliminación bloqueada por asociación).
- Las vistas se muestran en escritorio y en modo móvil.
- Cada integrante tiene commits propios en el historial de GitHub.
- Cada integrante responde individualmente al menos una pregunta de la Tabla 2.

## 5. Rúbrica de evaluación

La rúbrica (criterios cita literal del sílabo) vive en [`lp1-producto.md`](../../proyecto-integrador/u1/lp1-producto.md); no se duplica aquí. Para autoevaluarte antes de sustentar, usa la sección 2 del [laboratorio interactivo de S5](../interactivo/s05/index.html){ target=_blank }.
