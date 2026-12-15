# BomStart Web · Unidad 1 (ejemplo del docente)

Interfaz web del sistema de ventas **BomStart** que el docente construye en vivo de S1 a S4. Es la referencia del producto de la Unidad 1: **página web interactiva (plantillas + formularios)**. Tu equipo hace lo mismo sobre su propio dominio.

## Cómo ejecutarlo

Necesita un servidor HTTP, porque las plantillas y los datos se piden con `fetch` (con doble clic, `file://`, el navegador lo bloquea).

- **Visual Studio Code:** instala la extensión *Live Server*, abre esta carpeta y elige **Go Live** sobre `index.html`.
- **Node.js:** `npx serve .` y abre la dirección que muestra.
- **Python:** `python -m http.server 5500` y abre `http://localhost:5500`.

## Qué hay en cada archivo

| Archivo | Qué hace | Sesión |
|---|---|---|
| `index.html` | Inicio con indicadores calculados desde los datos. | S1, S3 |
| `data/productos.json`, `data/categorias.json` | Primer recurso web: la entidad `Producto` de POO, ahora en JSON. | S1 |
| `partials/header.html`, `partials/footer.html` | Plantillas reutilizables (cabecera, menú y pie). | S2 |
| `js/plantillas.js` | Inserta las plantillas en cada página y marca la ruta activa. | S2 |
| `css/app.css` | Estilos propios de la marca sobre Bootstrap 5. | S2 |
| `categorias.html`, `js/categorias.js` | Entidad de clasificación y relación 1 a N con productos. | S2, S4 |
| `productos.html`, `js/productos.js` | Listado dinámico, filtros con eventos, formulario de registro y edición. | S3, S4 |
| `js/validaciones.js` | Validación HTML5 + reglas propias, en vivo y al enviar. | S3 |
| `js/api.js` | Simula un backend: `listar`, `crear`, `actualizar`, `eliminar`. Mismo contrato que el DAO de la Unidad 2. | S4 |
| `login.html`, `js/login.js` | Interfaz de inicio de sesión (la autenticación real llega en la Unidad 3). | S2, S3 |

## Datos

Los cambios se guardan en el `localStorage` del navegador. **Reiniciar datos** (en Productos) vuelve a los archivos de `data/`.
