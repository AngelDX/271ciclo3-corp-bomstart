/**
 * Plantillas reutilizables (S2).
 * Cada elemento con data-include="partials/archivo.html" se reemplaza por el contenido de ese archivo.
 * Funciona solo servido por HTTP (Live Server, `npx serve`, etc.): con file:// el navegador bloquea fetch.
 * En la Unidad 2, Thymeleaf hará lo mismo en el servidor con th:replace="~{fragments/header}".
 */
async function cargarPlantillas() {
  const destinos = document.querySelectorAll('[data-include]');
  for (const destino of destinos) {
    const ruta = destino.getAttribute('data-include');
    try {
      const respuesta = await fetch(ruta);
      if (!respuesta.ok) throw new Error(`HTTP ${respuesta.status} al pedir ${ruta}`);
      destino.outerHTML = await respuesta.text();
    } catch (error) {
      destino.innerHTML = `<div class="alert alert-warning m-0">No se pudo cargar <code>${ruta}</code>. ¿Abriste la página con un servidor (Live Server) y no con doble clic?</div>`;
      console.error(error);
    }
  }
  marcarRutaActiva();
}

/** Resalta en el menú la página actual usando el atributo data-ruta. */
function marcarRutaActiva() {
  const pagina = document.body.dataset.pagina;
  document.querySelectorAll('[data-ruta]').forEach((enlace) => {
    const activa = enlace.dataset.ruta === pagina;
    enlace.classList.toggle('active', activa);
    if (activa) enlace.setAttribute('aria-current', 'page');
  });
}

// Promesa global: los scripts de cada página esperan a que las plantillas estén listas.
window.plantillasListas = cargarPlantillas();
