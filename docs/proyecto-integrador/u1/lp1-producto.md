# Lenguaje de Programación I - Producto de Unidad 1

**Plantilla-ejemplo del producto.** La estructura es exigible; el contenido se adapta al dominio del equipo.

## Producto

**Página web interactiva (plantillas + formularios)**

Página web interactiva con estructura cliente-servidor, plantillas reutilizables, formularios, validaciones e interacción con JavaScript.

En el ejemplo del docente (BomStart, sistema de ventas de una bodega) el producto está en [`lp1/u1-bomstart-web`](https://github.com/upeu271/271ciclo3-corp-bomstart/tree/main/lp1/u1-bomstart-web). Cada equipo entrega el suyo en `lp1/u1-<proyecto>-web` de su repositorio.

## 1. Componentes del producto

**Tabla 1. Componentes mínimos**

| Componente | Rol | Sesión |
|---|---|---|
| Estructura del proyecto (`index.html`, `css/`, `js/`, `data/`, `partials/`) servida por HTTP | Base ordenada de la aplicación web. | S1 |
| Entidad principal como recurso JSON (`data/<entidad>.json`) | Continuidad del modelo de POO como primer recurso web. | S1 |
| Vistas con HTML semántico, Bootstrap 5 y `css/app.css` | Interfaz responsive coherente con el prototipo de REQ. | S2 |
| Plantillas reutilizables (`partials/header.html`, `partials/footer.html`, `js/plantillas.js`) | Cabecera y pie escritos una sola vez. | S2 |
| Entidad de clasificación (`data/<clasificacion>.json`) y su vista | Relación 1 a N con la entidad principal. | S2 |
| Vista de la entidad principal generada desde los datos, con filtros | Interactividad con DOM y eventos. | S3 |
| Formulario con validación en vivo y selección del objeto relacionado | Datos correctos antes de enviarse. | S3 |
| Registro, edición y eliminación con `FormData`, reglas de negocio y de asociación | Procesamiento de datos. | S4 |
| Estados de carga, éxito y error, y resúmenes calculados | Interacción web y presentación de resultados. | S4 |
| `README.md` con instrucciones de ejecución y tabla de casos de prueba | Reproducibilidad y evidencia. | S4 |

**Figura 1. Producto de la unidad completo**

```mermaid
flowchart TB
    subgraph Navegador
        V["Vistas HTML + Bootstrap<br/>index · entidad · clasificación · login"]
        P["Plantillas<br/>partials/ + plantillas.js"]
        J["JavaScript<br/>vistas dinámicas · eventos · validación"]
        F["Formularios procesados<br/>FormData · reglas · estados"]
        A["api.js<br/>listar · crear · actualizar · eliminar"]
    end
    D[("data/*.json<br/>+ localStorage")]
    P --> V
    J --> V
    F --> A
    J --> A
    A -->|"HTTP (fetch)"| D
```

## 2. Rúbrica de evaluación

<!-- Los criterios se copian carácter por carácter del sílabo; toda desviación se justifica en prosa. -->
**Tabla 2. Rúbrica de evaluación**

| Criterio | Peso | CE / Nivel | A (20 pts) | B (15 pts) | C (10 pts) | D (5 pts) | Calificación obtenida |
|---|---:|---|---|---|---|---|---:|
| 1. Explica la arquitectura web, HTTP y la estructura cliente-servidor. | 15 | CE Programación-N1 | Explica con precisión el flujo request-response de su propia página (DevTools), métodos, códigos de estado y por qué necesita un servidor HTTP. | Explica el flujo con imprecisiones menores. | Explicación superficial o solo teórica, sin su proyecto. | No explica el flujo o confunde cliente y servidor. | |
| 2. Construye interfaces web con HTML, CSS y plantillas reutilizables. | 25 | CE Programación-N1 | Vistas semánticas y responsive (375, 820 y 1280 px), coherentes con el prototipo de REQ; cabecera y pie como plantillas en todas las páginas. | Cumple con detalles menores de semántica o diseño. | Vistas que se rompen en móvil o plantillas parciales. | Vistas estáticas sin estructura ni plantillas. | |
| 3. Aplica JavaScript, DOM, eventos y validación de formularios. | 25 | CE Programación-N1 | Vista generada desde los datos, filtros con eventos, delegación y validación en vivo con reglas propias y selección del objeto relacionado. | Cumple con una de las piezas incompleta. | Interactividad mínima o validación solo nativa. | Sin JavaScript funcional. | |
| 4. Integra formularios, procesamiento básico de datos y presentación responsive. | 20 | CE Programación-N1 | Registro, edición y eliminación sin recargar, conversión de tipos, reglas de negocio y de asociación, estados de carga y error, resúmenes calculados. | Flujo completo con detalles menores. | Solo registro o sin manejo de errores. | El formulario no procesa datos. | |
| 5. Sustentación | 15 | CG | Cada integrante demuestra su aporte, ejecuta la demo con un caso de éxito y uno de error, y responde con dominio. | Demo completa; respuestas con imprecisiones menores. | Demo parcial o respuestas superficiales. | No demuestra autoría. | |

Nota final = suma de (`Peso` / 100 × `Puntos de la calificación obtenida`) = ____ / 20.

Los criterios 1 a 4 son cita literal del sílabo 2026-2 (Unidad 1, criterios 1 a 4); el criterio 5 corresponde al criterio 5 del sílabo ("Sustenta la página web interactiva como producto de unidad"). El sílabo no fija pesos por criterio: los pesos de la tabla son una **propuesta del docente** y deben confirmarse con la coordinación antes de publicarse a los estudiantes.

**Tabla 3. Subaspectos de la sustentación**

| Subaspecto | Qué observa |
|---|---|
| 1. Aporte individual | Cada integrante demuestra lo que construyó. |
| 2. Comunicación y orden | Claridad, estructura, tiempo y lenguaje técnico. |
| 3. Presentación personal y actitud | Puntualidad, vestimenta adecuada, actitud profesional, honestidad y coherencia con los valores institucionales. |
| 4. Repositorio y estándares | Topics académicos, organización y commits ([guía](../index.md)). |
| 5. MkDocs o equivalente | Documentación publicada, navegable y alineada. |
| 6. Pitch o demo ejecutiva | Introducción breve del producto y su avance. |

## 3. Trazabilidad

| Criterio del producto | Sesiones que lo construyen | Evidencia en el repositorio |
|---|---|---|
| 1. Arquitectura web y HTTP | S1 | Análisis request-response (informe S1), `data/<entidad>.json`. |
| 2. Interfaces y plantillas | S2 | `partials/`, `js/plantillas.js`, `css/app.css`, vistas HTML. |
| 3. JavaScript, DOM, eventos y validación | S3 | `js/<entidad>.js`, `js/validaciones.js`. |
| 4. Formularios y procesamiento | S4 | `js/api.js`, `js/ui.js`, tabla de casos de prueba en el `README.md`. |
| 5. Sustentación | S5 | Video pitch, demo, historial de commits por integrante. |

El producto de esta unidad es la interfaz que, en la Unidad 2, se conecta a una aplicación MVC con Spring Boot: las vistas pasan a plantillas Thymeleaf, `api.js` se reemplaza por controladores y DAO, y `data/*.json` por la base de datos diseñada en BD1. Las pantallas siguen el prototipo de REQ.
