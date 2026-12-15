# S2 - Interfaces web con HTML, CSS y plantillas reutilizables

*Por: Angel Rosendo Condori Coaquira - 2027*

[🧩 Abrir los laboratorios interactivos de S2](../interactivo/s02/index.html){ .md-button .md-button--primary target=_blank } [📦 Código de ejemplo BomStart](https://github.com/upeu271/271ciclo3-corp-bomstart/tree/main/lp1/u1-bomstart-web){ .md-button target=_blank }

## 1. Introducción

Tiempo: 20 min.

### 1.1 Presentación de la sesión

Un sistema puede tener buenos datos y aun así no usarse: si la pantalla está desordenada, si en el celular hay que hacer zoom para leer un precio o si cada página tiene un menú distinto, el usuario se pierde y vuelve al cuaderno. La interfaz es la parte del sistema que el usuario sí ve. Construirla bien exige separar tres cosas: qué significa cada parte de la página, cómo se ve en cualquier pantalla y cómo evitar escribir lo mismo en cada página.

### 1.2 Índice

1. Estructura semántica con HTML5.
2. Estilos con CSS: selectores, modelo de caja y Flexbox.
3. Diseño responsive con Bootstrap.
4. Plantillas reutilizables.
5. Entidad de clasificación relacionada con la entidad inicial.

### 1.3 Propósito de aprendizaje

Al concluir la clase, estarás en condiciones de:

- **Construir** vistas responsive de objetos relacionados usando plantillas reutilizables y **representar** su asociación en la interfaz.

### 1.4 Producto de sesión

Vistas `index.html`, `productos.html`, `categorias.html` y `login.html` con HTML semántico, `Bootstrap 5` y `css/app.css` propio; cabecera y pie en `partials/header.html` y `partials/footer.html`, insertados con `js/plantillas.js`; entidad de clasificación `Categoria` en `data/categorias.json`, asociada a `Producto` por `categoriaId` y visible en la tabla.

### 1.5 Metodología

**Tabla 1. Metodología de la sesión**

| Actividades a Realizar en el Periodo | Orientaciones generales (Orientaciones Metodológicas) | Material de estudio recomendado |
|---|---|---|
| Revisión previa individual | Revisar las etiquetas HTML5 y el prototipo de pantallas que tu equipo hizo en Ingeniería de Requerimientos. | Presentaciones *Fundamentos HTML*, *Fundamentos CSS*, *CSS avanzado* y *Frameworks CSS* (aula virtual); laboratorio interactivo S2, secciones 1 a 4. |
| Clase presencial | El docente maqueta en vivo una vista de BomStart a partir de su prototipo; cada equipo replica con su dominio y su prototipo de REQ. | Pasos 3.1 a 3.6 de esta guía; laboratorio interactivo S2, secciones 5 a 7. |
| Evaluación formativa | Revisión de las vistas en escritorio y móvil, y de las plantillas. La evidencia se completa fuera del aula. | Indicaciones de entrega (4.3), rúbrica de evaluación (4.6). |

### 1.6 Motivación de la sesión

#### 1.6.1 Caso: el menú que nadie actualizó

Un equipo de estudiantes (caso hipotético) entregó un sistema de ventas con ocho páginas. Cada una tenía su propio menú copiado y pegado. En la semana 10 agregaron el módulo de reportes y actualizaron el menú en cinco páginas; en las otras tres se olvidaron. Durante la sustentación, el docente entró a "Clientes" y el enlace a "Reportes" no estaba. Además, en el celular del docente la tabla de productos se salía de la pantalla.

**Preguntas de análisis**

**Activación de conocimientos previos**

1. En una página que hayas hecho, ¿cuántas veces escribiste el mismo menú o el mismo pie?

**Comprensión**

1. ¿Qué tendría que cambiar en la forma de construir las páginas para que agregar "Reportes" al menú sea un cambio en un solo lugar?
2. ¿Qué debería hacer una tabla de diez columnas cuando la pantalla mide 375 píxeles de ancho?

### 1.7 Ubicación en el curso

- Unidad: U1 - Fundamentos del Desarrollo Web.
- Producto del curso: Sistema Web MVC Empresarial.
- Producto de unidad: Página web interactiva (plantillas + formularios).
- Avance del producto en esta sesión: vistas responsive con plantillas reutilizables y la entidad de clasificación relacionada.

**Figura 1. Roadmap del producto de la unidad**

```mermaid
flowchart TB
    A["S1: Estructura y primer recurso web"] --> B["S2: Vistas responsive con plantillas"] --> C["S3: Vistas dinámicas y validación"] --> D["S4: Formularios procesados"] --> E["S5: Evaluación U1"]
    classDef done fill:#e8f5e9,stroke:#2e7d32,color:#111;
    classDef today fill:#ffe08a,stroke:#9a6b00,stroke-width:2px,color:#111;
    class A done;
    class B today;
```

## 2. Explica

Tiempo: 25 min.

### 2.1 Arquitectura de la sesión

**Figura 2. Cómo se arma cada vista de BomStart**

```mermaid
flowchart TB
    H["partials/header.html"] --> P["productos.html<br/>(huecos data-include)"]
    F["partials/footer.html"] --> P
    J["js/plantillas.js<br/>fetch + outerHTML"] --> P
    B["Bootstrap 5 (CDN)"] --> P
    C["css/app.css<br/>(marca propia)"] --> P
    P --> V["Vista completa y responsive"]
```

Lectura del diagrama: cada página trae solo su contenido propio y deja huecos donde van la cabecera y el pie; `plantillas.js` los pide por HTTP y los inserta. Bootstrap aporta la rejilla y los componentes, y `app.css` la identidad de la marca. En la Unidad 2, Thymeleaf hará el mismo ensamblaje en el servidor.

### 2.2 Estructura semántica con HTML5

El **HTML semántico** usa cada etiqueta según lo que *significa* el contenido, no según cómo se ve. Un `<nav>` y un `<div>` pueden verse igual, pero solo el primero le dice al navegador, a los lectores de pantalla y a los buscadores que ahí está la navegación.

**Tabla 2. Etiquetas de estructura**

| Etiqueta | Significa | En BomStart |
|---|---|---|
| `<header>` | Cabecera de la página o de una sección. | Marca y menú. |
| `<nav>` | Navegación principal. | Inicio, Productos, Categorías. |
| `<main>` | Contenido principal; uno solo por página. | La tabla de productos. |
| `<section>` | Bloque temático con título propio. | Resumen del inventario. |
| `<article>` | Contenido con sentido propio. | Tarjeta de una categoría. |
| `<aside>` | Complemento del contenido principal. | Formulario lateral de nueva categoría. |
| `<footer>` | Pie de página o de sección. | Créditos del proyecto. |

Para tablas y formularios, la semántica también cuenta: `<thead>`, `<th scope="col">` y `<caption>` en las tablas; `<label for>` unido a cada `<input id>` en los formularios.

### 2.3 Estilos con CSS: selectores, modelo de caja y Flexbox

**CSS** (Cascading Style Sheets) define cómo se presenta el HTML. Una regla tiene un **selector** (a quién aplica) y **declaraciones** (qué cambia).

**Tabla 3. Selectores esenciales**

| Selector | Elige | Ejemplo |
|---|---|---|
| `etiqueta` | Todas las etiquetas de ese tipo. | `td { padding: 8px; }` |
| `.clase` | Elementos con esa clase. | `.indicador { border-left: 4px solid; }` |
| `#id` | El elemento con ese id (único). | `#tabla-productos` |
| `[atributo]` | Por atributo. | `[data-ruta="productos"]` |
| `a b` / `a > b` | Descendiente / hijo directo. | `.navbar .nav-link` |
| `:hover`, `:nth-child()`, `:not()` | Estados y posiciones. | `tr:hover`, `li:not(.agotado)` |

Todo elemento es una **caja**: contenido, `padding` (relleno interno), `border` y `margin` (espacio externo). Con `box-sizing: border-box`, el `width` incluye el relleno y el borde, por eso la caja mide lo que declaras; Bootstrap lo activa para todos los elementos.

**Flexbox** alinea elementos en una fila o una columna desde el contenedor: `display: flex`, `justify-content` (eje principal), `align-items` (eje cruzado), `flex-wrap` y `gap`. En el proyecto, la barra de título de Productos usa `d-flex justify-content-between` para poner el título a la izquierda y los botones a la derecha.

### 2.4 Diseño responsive con Bootstrap

El **diseño responsive** hace que una misma página se adapte a cualquier ancho de pantalla. La base es la etiqueta `<meta name="viewport" content="width=device-width, initial-scale=1">` y las **media queries** de CSS. **Bootstrap 5** es un *framework* CSS que ya trae resuelto lo común: una rejilla de 12 columnas, componentes (barra de navegación, tarjetas, tablas, formularios, modales) y utilidades (`mt-3`, `d-flex`, `text-end`).

**Tabla 4. Puntos de quiebre de la rejilla de Bootstrap**

| Prefijo | Ancho mínimo | Dispositivo típico |
|---|---:|---|
| (ninguno) | 0 px | Celular vertical |
| `sm` | 576 px | Celular horizontal |
| `md` | 768 px | Tablet |
| `lg` | 992 px | Laptop |
| `xl` | 1200 px | Escritorio |
| `xxl` | 1400 px | Pantalla grande |

Las clases se leen "desde este ancho en adelante". `col-12 col-sm-6 col-lg-3` significa: una tarjeta por fila en celular, dos desde 576 px y cuatro desde 992 px.

En el proyecto, la tabla de productos va dentro de `.table-responsive` (se desliza horizontalmente en el celular en lugar de romper el diseño) y las categorías usan la rejilla para pasar de una a cuatro columnas.

### 2.5 Plantillas reutilizables

Una **plantilla reutilizable** es un fragmento de interfaz que se escribe una vez y se incluye en varias páginas. Evita la **duplicación**: si el menú cambia, se edita un solo archivo.

En la Unidad 1 lo resolvemos en el navegador: cada página marca un hueco con `data-include` y `plantillas.js` pide el fragmento con `fetch` y lo inserta. Como es una petición HTTP, el proyecto debe servirse con Live Server (S1). En la Unidad 2, el motor de plantillas **Thymeleaf** hará lo mismo en el servidor con `th:replace`, antes de enviar la página.

### 2.6 Entidad de clasificación relacionada con la entidad inicial

Una **entidad de clasificación** agrupa a la entidad principal: un producto pertenece a una categoría y una categoría tiene muchos productos (relación **1 a N**). En los datos, la relación se representa con una referencia: el producto guarda el `id` de su categoría (`categoriaId`), igual que una clave foránea en BD1.

En el proyecto, `data/categorias.json` tiene las categorías y cada producto de `data/productos.json` tiene su `categoriaId`. La interfaz muestra la asociación en dos lugares: la columna *Categoría* de la tabla y el `<select>` del formulario.

## 3. Aplica: actividad práctica guiada

Tiempo: 2h.

**Actividad:** maquetar las vistas del sistema a partir del prototipo de REQ, con HTML semántico, Bootstrap y plantillas reutilizables, e incorporar la entidad de clasificación (Producto de la sesión en 1.4).

**Propósito de la actividad:** que tu interfaz se vea bien en cualquier pantalla y que agregar un enlace al menú sea un cambio en un solo archivo.

**Orientaciones metodológicas:** el docente construye BomStart paso a paso y lo verifica en el modo móvil de DevTools (`Ctrl + Shift + M`); cada equipo replica sobre su dominio. Un commit por paso.

**Actividades para realizar:**

- **3.1** Verificar el punto de partida.
- **3.2** Maquetar la vista principal con HTML semántico y Bootstrap.
- **3.3** Separar la cabecera y el pie en plantillas.
- **3.4** Cargar las plantillas con `plantillas.js`.
- **3.5** Agregar la identidad visual con `app.css`.
- **3.6** Incorporar la entidad de clasificación y su relación.

### 3.1 Verificar el punto de partida

El proyecto de S1 debe abrirse con Live Server y `data/productos.json` debe responder `200`. Ten a la vista el prototipo de pantallas de tu equipo (REQ).

**Producto del paso:** proyecto de S1 funcionando y prototipo de referencia elegido.

### 3.2 Maquetar la vista principal con HTML semántico y Bootstrap

Crea `productos.html`. Enlaza Bootstrap y Bootstrap Icons desde el CDN en el `<head>` y el JavaScript de Bootstrap antes de cerrar el `<body>`:

```html
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="utf-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Productos · BomStart</title>
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
  <link rel="stylesheet" href="css/app.css">
</head>
<body data-pagina="productos">
  <main class="container py-4">
    <div class="d-flex flex-wrap gap-2 justify-content-between align-items-center mb-3">
      <h1 class="h3 m-0">Productos</h1>
      <button class="btn btn-bom"><i class="bi bi-plus-lg"></i> Nuevo producto</button>
    </div>
    <div class="table-responsive">
      <table class="table table-hover align-middle">
        <caption class="small">Productos registrados</caption>
        <thead class="table-light">
          <tr>
            <th scope="col">Código</th><th scope="col">Nombre</th><th scope="col">Categoría</th>
            <th scope="col" class="text-end">Precio</th><th scope="col" class="text-end">Stock</th>
          </tr>
        </thead>
        <tbody id="tabla-productos">
          <tr><td>ABR-001</td><td>Arroz superior 5 kg</td><td>Abarrotes</td><td class="text-end">S/ 24.90</td><td class="text-end">18</td></tr>
        </tbody>
      </table>
    </div>
  </main>
  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
```

Por ahora escribe dos o tres filas a mano; en S3 las generará JavaScript. Verifica en modo móvil que la tabla se desliza sin romper la página.

**Error frecuente:** en el celular todo se ve diminuto. Falta la etiqueta `<meta name="viewport">`.

**Producto del paso:** `productos.html` responsive, comparado con el prototipo.

### 3.3 Separar la cabecera y el pie en plantillas

Crea `partials/header.html` con la barra de navegación de Bootstrap. Cada enlace lleva `data-ruta` para poder marcar la página activa:

```html
<nav class="navbar navbar-expand-lg navbar-dark bg-bom shadow-sm">
  <div class="container">
    <a class="navbar-brand fw-bold" href="index.html"><i class="bi bi-shop"></i> BomStart</a>
    <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#menu"
            aria-controls="menu" aria-expanded="false" aria-label="Abrir menú">
      <span class="navbar-toggler-icon"></span>
    </button>
    <div class="collapse navbar-collapse" id="menu">
      <ul class="navbar-nav ms-auto">
        <li class="nav-item"><a class="nav-link" data-ruta="index" href="index.html">Inicio</a></li>
        <li class="nav-item"><a class="nav-link" data-ruta="productos" href="productos.html">Productos</a></li>
        <li class="nav-item"><a class="nav-link" data-ruta="categorias" href="categorias.html">Categorías</a></li>
      </ul>
    </div>
  </div>
</nav>
```

Haz lo mismo con `partials/footer.html`. En cada página, deja los huecos:

```html
<body data-pagina="productos">
  <div data-include="partials/header.html"></div>
  <main class="container py-4">...</main>
  <div data-include="partials/footer.html"></div>
```

**Producto del paso:** cabecera y pie en `partials/`, y huecos en todas las páginas.

### 3.4 Cargar las plantillas con `plantillas.js`

Crea `js/plantillas.js` e inclúyelo en cada página, después del script de Bootstrap:

```js
async function cargarPlantillas() {
  for (const destino of document.querySelectorAll('[data-include]')) {
    const ruta = destino.getAttribute('data-include');
    const respuesta = await fetch(ruta);
    destino.outerHTML = await respuesta.text();
  }
  // marca como activo el enlace de la página actual
  const pagina = document.body.dataset.pagina;
  document.querySelectorAll('[data-ruta]').forEach((a) =>
    a.classList.toggle('active', a.dataset.ruta === pagina));
}
window.plantillasListas = cargarPlantillas();
```

Abre Network: verás una petición a `header.html` y otra a `footer.html`. La versión completa del ejemplo (con manejo de errores) está en [`js/plantillas.js`](https://github.com/upeu271/271ciclo3-corp-bomstart/blob/main/lp1/u1-bomstart-web/js/plantillas.js).

**Error frecuente:** la cabecera no aparece y la consola dice `Failed to fetch`. Abriste la página con doble clic; usa Live Server.

**Producto del paso:** las cuatro páginas comparten la misma cabecera y pie, y el menú marca la página activa.

### 3.5 Agregar la identidad visual con `app.css`

No modifiques Bootstrap: agrega encima solo lo propio de la marca, con variables CSS:

```css
:root { --bom: #0f5f8c; --bom-oscuro: #0a4566; --bom-acento: #f5a524; }
.bg-bom { background-color: var(--bom); }
.btn-bom {
  --bs-btn-bg: var(--bom); --bs-btn-border-color: var(--bom);
  --bs-btn-hover-bg: var(--bom-oscuro); --bs-btn-color: #fff; --bs-btn-hover-color: #fff;
}
.indicador { border-left: 4px solid var(--bom-acento); transition: transform .2s ease; }
.indicador:hover { transform: translateY(-3px); }
```

Arma también `index.html` (portada con indicadores) y `login.html` (formulario de inicio de sesión centrado, solo interfaz).

**Producto del paso:** las vistas tienen la identidad visual del equipo, coherente con el prototipo.

### 3.6 Incorporar la entidad de clasificación y su relación

1. Crea `data/categorias.json` con al menos cuatro categorías (`id`, `nombre`, `descripcion`).
2. Agrega `categoriaId` a cada producto de `data/productos.json`.
3. Crea `categorias.html` con una tarjeta por categoría usando la rejilla:

    ```html
    <div class="row g-3">
      <div class="col-12 col-sm-6 col-lg-3">
        <article class="card h-100">
          <div class="card-body">
            <h2 class="h5 card-title">Abarrotes</h2>
            <p class="card-text small text-secondary">Arroz, azúcar, fideos y aceite.</p>
          </div>
          <div class="card-footer bg-transparent small">3 productos</div>
        </article>
      </div>
      <!-- una tarjeta por categoría -->
    </div>
    ```

4. En la tabla de productos, la columna *Categoría* muestra el nombre de la categoría (no el número).

Verifica las tarjetas en 375, 820 y 1280 px.

**Producto del paso:** entidad de clasificación con su vista y la asociación visible en la tabla de productos.

**Evidencia de aprendizaje:** vistas responsive de objetos relacionados que comparten plantillas reutilizables (refleja el 1.4).

## 4. Crea: actividad autónoma

Tiempo: 3h fuera del aula.

### 4.1 Actividad

Completa la interfaz de tu proyecto integrador y documenta la relación entre tus entidades.

1. Maqueta todas las pantallas del prototipo de REQ que correspondan a la entidad principal y a la de clasificación.
2. Verifica cada vista en 375, 820 y 1280 px y corrige lo que se rompa.
3. Agrega al menú un enlace nuevo y demuestra que solo cambiaste `partials/header.html` (captura del `git diff`).
4. Documenta la relación entre tus entidades con un diagrama Mermaid (`erDiagram`) y una tabla con ejemplos.
5. Recorre el laboratorio interactivo S2 completo y resuelve su mini-quiz.

### 4.2 Propósito

Que la interfaz de tu sistema sea coherente, adaptable y fácil de mantener, y que la relación entre tus dos entidades se vea en las pantallas.

Esta actividad autónoma se desarrolla sobre el proyecto de fin de curso del equipo. El producto de la unidad se construye por acumulación de los avances de cada sesión; por eso, la evidencia de esta sesión debe incorporarse a la documentación del proyecto.

### 4.3 Indicaciones

Entrega un PDF con el siguiente nombre:

```text
S02_Equipo##_ApellidoNombre.pdf
```

Cada captura de pantalla del informe debe mostrar, sin recortar, el reloj del sistema (fecha y hora) y tu usuario o foto de perfil (Windows, VS Code o navegador) visibles en pantalla.

#### 4.3.1 Estructura del informe

**Datos del estudiante:** nombre, equipo, sesión, rol o aporte realizado, link de GitHub.

**Evidencia técnica:** capturas con una breve explicación, organizadas en los mismos bloques de la rúbrica (4.6).

**Error o hallazgo:** un error real diagnosticado.

**Reflexión técnica breve** (5 a 8 líneas):

```text
¿Qué decisiones de la interfaz tomaste por el significado del contenido (HTML) y cuáles por su
apariencia (CSS)? ¿Qué ganarías y qué perderías si no usaras plantillas reutilizables?
```

**Anexo: Feedback de la sesión** (última hoja del PDF)

1. ¿Cuál es el aprendizaje más importante que te llevas de la clase de hoy?
2. ¿Qué punto de la clase te resultó más confuso o te dejó con dudas?
3. ¿Tienes alguna pregunta que te gustaría que sea respondida la siguiente clase?
4. Sobre tu nivel de comprensión: ¡Entendido! / Más o menos / Necesito ayuda.
5. ¿Cómo puedo ayudarte a comprender mejor el tema?
6. ¿Cómo te autoevaluarías? Muy comprometido/a / Comprometido/a / Poco comprometido/a.
7. Mi satisfacción con la clase fue... (del 1 al 10).

### 4.4 Criterios mínimos de aceptación

- El archivo respeta el nombre solicitado.
- Las vistas usan `header`, `nav`, `main` y `footer`, y cada `input` tiene su `label`.
- Las vistas se ven correctamente en 375, 820 y 1280 px (capturas de las tres medidas).
- La cabecera y el pie existen una sola vez en `partials/` y se cargan en todas las páginas.
- La entidad de clasificación existe en datos y en interfaz, y su relación con la principal se ve en la tabla.
- Cada captura muestra reloj y usuario o perfil; las fechas son coherentes con los commits de GitHub.
- Incluye un error o hallazgo, la reflexión y el Anexo de feedback.

### 4.5 Preguntas de defensa

1. ¿Por qué usaste `<main>` y `<nav>` en lugar de `<div>`? ¿Qué gana el usuario?
2. Si mañana se agrega "Ventas" al menú, ¿cuántos archivos cambias y por qué?
3. ¿Qué clases hacen que tus tarjetas pasen de una a cuatro por fila? ¿Desde qué ancho?
4. ¿Cómo se representa la relación entre tus dos entidades en los datos y dónde se ve en la interfaz?

### 4.6 Rúbrica de evaluación

**Tabla 5. Rúbrica de evaluación**

| Criterio | Peso (%) | A (20 pts) | B (15 pts) | C (10 pts) | D (5 pts) | Nivel obtenido |
|---|---:|---|---|---|---|---:|
| 1. Estructura semántica y accesible* | 20 | Etiquetas semánticas correctas, tablas con `th` y `caption`, `label` en todos los campos. | Semántica correcta con detalles menores. | Mezcla `div` donde corresponde semántica, o campos sin `label`. | Estructura solo con `div`. | |
| 2. Diseño responsive con Bootstrap* | 30 | Correcto en 375, 820 y 1280 px; uso adecuado de la rejilla y componentes; coherente con el prototipo. | Correcto en dos medidas o pequeñas diferencias con el prototipo. | Se rompe en móvil o se aleja del prototipo. | No es responsive. | |
| 3. Plantillas reutilizables* | 25 | Cabecera y pie en `partials/`, cargados en todas las páginas, con ruta activa; `git diff` de un solo archivo. | Plantillas funcionando sin ruta activa o en alguna página falta. | Plantillas creadas pero el menú sigue duplicado en algunas páginas. | Sin plantillas. | |
| 4. Entidad de clasificación y su relación* | 25 | Datos, vista y asociación visibles; diagrama de la relación correcto. | Relación visible con documentación incompleta. | Entidad creada sin asociación visible. | No hay entidad de clasificación. | |

\* Agregado manual (el criterio no es cita literal del sílabo).

Nota final = suma de (`Peso` / 100 × `Puntos del nivel obtenido`) = ____ / 20.

Para usar la rúbrica con IA, solicita:

```text
Evalúa el PDF usando la rúbrica de la sesión (A=20, B=15, C=10, D=5).
Justifica cada nivel, verifica reloj y usuario visibles y coherencia con los commits.
Calcula la nota: suma de (Peso/100 × Puntos). Indica 2 fortalezas y 2 recomendaciones.
```

## 5. Cierre

Tiempo: 5 min.

**Resumen breve:** HTML dice qué es cada parte, CSS cómo se ve y Bootstrap la adapta a cualquier pantalla. Las plantillas evitan la duplicación y la entidad de clasificación ya aparece relacionada con la principal.

**Dinámica participativa:** el docente muestra la vista de un equipo en el modo móvil de DevTools; el aula identifica qué clase de Bootstrap hace cada cambio al pasar de 375 a 1280 px.

**Metacognición:** ¿qué parte de tu interfaz cambiarías primero si un usuario real la probara en su celular?

**Proyección:** en S3 la tabla deja de escribirse a mano: JavaScript la genera desde los datos, reacciona a los filtros y valida el formulario mientras el usuario escribe.

## Bibliografía

- Freeman, E., & Robson, E. (2012). *Head First HTML and CSS* (2.ª ed.). O'Reilly Media.
- Bootstrap Team. (s. f.). *Bootstrap 5.3 documentation*. https://getbootstrap.com/docs/5.3/
- MDN Web Docs. (s. f.). *Elementos HTML*. Mozilla. https://developer.mozilla.org/es/docs/Web/HTML/Element
- MDN Web Docs. (s. f.). *Conceptos básicos de Flexbox*. Mozilla. https://developer.mozilla.org/es/docs/Web/CSS/CSS_flexible_box_layout/Basic_concepts_of_flexbox
- MEDIAactive. (2020). *Aprender HTML5, CSS3 y JavaScript con 100 ejercicios* (1.ª ed.). Marcombo.
