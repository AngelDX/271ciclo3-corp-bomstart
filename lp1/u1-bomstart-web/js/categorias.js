/**
 * Página Categorías: tarjetas generadas desde los datos y relación 1:N con productos (S2-S4).
 * Una categoría con productos no se puede eliminar (regla de asociación).
 */
(async function () {
  await window.plantillasListas;

  const contenedor = document.getElementById('lista-categorias');
  const formulario = document.getElementById('form-categoria');
  const reglas = {
    nombre: (v) => (v.trim().length >= 3 ? '' : 'Escribe al menos 3 caracteres.'),
  };
  const validarTodo = Validaciones.activar(formulario, reglas);
  let categorias = [];
  let productos = [];

  function tarjetaHTML(c) {
    const suyos = productos.filter((p) => p.categoriaId === c.id);
    return `<div class="col-12 col-sm-6 col-lg-3">
      <article class="card h-100 tarjeta-categoria" data-id="${c.id}">
        <div class="card-body">
          <h2 class="h5 card-title">${UI.escapar(c.nombre)}</h2>
          <p class="card-text small text-secondary">${UI.escapar(c.descripcion || 'Sin descripción')}</p>
        </div>
        <div class="card-footer d-flex justify-content-between align-items-center bg-transparent">
          <a href="productos.html" class="small">${suyos.length} producto${suyos.length === 1 ? '' : 's'}</a>
          <button class="btn btn-sm btn-outline-danger" data-accion="eliminar" aria-label="Eliminar ${UI.escapar(c.nombre)}"><i class="bi bi-trash"></i></button>
        </div>
      </article>
    </div>`;
  }

  function pintar() {
    contenedor.innerHTML = categorias.map(tarjetaHTML).join('');
  }

  contenedor.addEventListener('click', async (evento) => {
    const boton = evento.target.closest('[data-accion="eliminar"]');
    if (!boton) return;
    const id = Number(boton.closest('[data-id]').dataset.id);
    const categoria = categorias.find((c) => c.id === id);
    if (productos.some((p) => p.categoriaId === id)) {
      UI.avisar(`No puedes eliminar "${categoria.nombre}": tiene productos asociados.`, 'danger');
      return;
    }
    if (!confirm(`¿Eliminar la categoría "${categoria.nombre}"?`)) return;
    await Api.eliminar('categorias', id);
    categorias = categorias.filter((c) => c.id !== id);
    pintar();
    UI.avisar('Categoría eliminada.', 'warning');
  });

  formulario.addEventListener('submit', async (evento) => {
    evento.preventDefault();
    if (!validarTodo()) return;
    const datos = Object.fromEntries(new FormData(formulario));
    const nombre = datos.nombre.trim();
    if (categorias.some((c) => c.nombre.toLowerCase() === nombre.toLowerCase())) {
      formulario.nombre.classList.add('is-invalid');
      formulario.nombre.parentElement.querySelector('.invalid-feedback').textContent = 'Esa categoría ya existe.';
      return;
    }
    const boton = formulario.querySelector('button[type="submit"]');
    await UI.conCarga(boton, async () => {
      categorias.push(await Api.crear('categorias', { nombre, descripcion: datos.descripcion.trim() }));
    });
    formulario.reset();
    Validaciones.limpiar(formulario);
    pintar();
    UI.avisar('Categoría registrada.');
  });

  [categorias, productos] = await Promise.all([Api.listar('categorias'), Api.listar('productos')]);
  pintar();
})();
