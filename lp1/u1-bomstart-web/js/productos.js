/**
 * Página Productos: listado dinámico (S3), filtros con eventos (S3)
 * y formulario de registro/edición con procesamiento de datos (S4).
 */
(async function () {
  await window.plantillasListas;

  // ---------- Referencias al DOM ----------
  const cuerpoTabla = document.getElementById('tabla-productos');
  const resumen = document.getElementById('resumen');
  const filtroTexto = document.getElementById('filtro-texto');
  const filtroCategoria = document.getElementById('filtro-categoria');
  const filtroStockBajo = document.getElementById('filtro-stock-bajo');
  const formulario = document.getElementById('form-producto');
  const tituloModal = document.getElementById('titulo-modal');
  const botonGuardar = document.getElementById('btn-guardar');
  const modal = new bootstrap.Modal(document.getElementById('modal-producto'));

  const STOCK_MINIMO = 5;
  let productos = [];
  let categorias = [];

  const validarTodo = Validaciones.activar(formulario, Validaciones.reglasProducto);

  // ---------- Carga inicial ----------
  async function cargar() {
    cuerpoTabla.innerHTML = '<tr><td colspan="7" class="text-center py-4"><span class="spinner-border spinner-border-sm"></span> Cargando...</td></tr>';
    try {
      [productos, categorias] = await Promise.all([Api.listar('productos'), Api.listar('categorias')]);
      llenarCategorias();
      pintar();
    } catch (e) {
      cuerpoTabla.innerHTML = `<tr><td colspan="7" class="text-danger">${UI.escapar(e.message)}</td></tr>`;
    }
  }

  /** Llena los dos <select> de categorías: el del filtro y el del formulario (objeto relacionado). */
  function llenarCategorias() {
    const opciones = categorias.map((c) => `<option value="${c.id}">${UI.escapar(c.nombre)}</option>`).join('');
    filtroCategoria.innerHTML = `<option value="">Todas las categorías</option>${opciones}`;
    formulario.categoriaId.innerHTML = `<option value="">Elige...</option>${opciones}`;
  }

  const nombreCategoria = (id) => categorias.find((c) => c.id === Number(id))?.nombre ?? 'Sin categoría';

  // ---------- Generación dinámica de la vista ----------
  function filtrados() {
    const texto = filtroTexto.value.trim().toLowerCase();
    const categoria = filtroCategoria.value;
    return productos.filter((p) =>
      (!texto || p.nombre.toLowerCase().includes(texto) || p.codigo.toLowerCase().includes(texto)) &&
      (!categoria || p.categoriaId === Number(categoria)) &&
      (!filtroStockBajo.checked || p.stock < STOCK_MINIMO));
  }

  function filaHTML(p) {
    const stockBajo = p.stock < STOCK_MINIMO;
    return `<tr data-id="${p.id}">
      <td><code>${UI.escapar(p.codigo)}</code></td>
      <td>${UI.escapar(p.nombre)}</td>
      <td><span class="badge text-bg-light border">${UI.escapar(nombreCategoria(p.categoriaId))}</span></td>
      <td class="text-end">${UI.soles(p.precio)}</td>
      <td class="text-end ${stockBajo ? 'text-danger fw-semibold' : ''}">${p.stock}${stockBajo ? ' <i class="bi bi-exclamation-triangle" title="Stock bajo"></i>' : ''}</td>
      <td>${p.activo ? '<span class="badge text-bg-success">Activo</span>' : '<span class="badge text-bg-secondary">Inactivo</span>'}</td>
      <td class="text-end text-nowrap">
        <button class="btn btn-sm btn-outline-primary" data-accion="editar" aria-label="Editar ${UI.escapar(p.nombre)}"><i class="bi bi-pencil"></i></button>
        <button class="btn btn-sm btn-outline-danger" data-accion="eliminar" aria-label="Eliminar ${UI.escapar(p.nombre)}"><i class="bi bi-trash"></i></button>
      </td>
    </tr>`;
  }

  function pintar() {
    const lista = filtrados();
    cuerpoTabla.innerHTML = lista.length
      ? lista.map(filaHTML).join('')
      : '<tr><td colspan="7" class="text-center text-secondary py-4">No hay productos que coincidan con el filtro.</td></tr>';
    const valorInventario = lista.reduce((suma, p) => suma + p.precio * p.stock, 0);
    resumen.textContent = `${lista.length} de ${productos.length} productos · Inventario: ${UI.soles(valorInventario)}`;
  }

  // ---------- Eventos de filtro: cada cambio vuelve a pintar ----------
  filtroTexto.addEventListener('input', pintar);
  filtroCategoria.addEventListener('change', pintar);
  filtroStockBajo.addEventListener('change', pintar);

  // ---------- Delegación de eventos: un solo listener para todos los botones de la tabla ----------
  cuerpoTabla.addEventListener('click', async (evento) => {
    const boton = evento.target.closest('button[data-accion]');
    if (!boton) return;
    const id = Number(boton.closest('tr').dataset.id);
    const producto = productos.find((p) => p.id === id);
    if (boton.dataset.accion === 'editar') abrirFormulario(producto);
    if (boton.dataset.accion === 'eliminar' && confirm(`¿Eliminar "${producto.nombre}"?`)) {
      await Api.eliminar('productos', id);
      productos = productos.filter((p) => p.id !== id);
      pintar();
      UI.avisar(`Se eliminó ${producto.nombre}.`, 'warning');
    }
  });

  // ---------- Formulario (S4) ----------
  document.getElementById('btn-nuevo').addEventListener('click', () => abrirFormulario(null));

  function abrirFormulario(producto) {
    formulario.reset();
    Validaciones.limpiar(formulario);
    tituloModal.textContent = producto ? 'Editar producto' : 'Nuevo producto';
    formulario.id.value = producto?.id ?? '';
    if (producto) {
      formulario.codigo.value = producto.codigo;
      formulario.nombre.value = producto.nombre;
      formulario.precio.value = producto.precio;
      formulario.stock.value = producto.stock;
      formulario.categoriaId.value = producto.categoriaId;
      formulario.activo.checked = producto.activo;
    }
    modal.show();
  }

  /** Convierte el FormData (todo texto) en un objeto Producto con los tipos correctos. */
  function leerProducto(form) {
    const datos = Object.fromEntries(new FormData(form));
    return {
      codigo: datos.codigo.trim().toUpperCase(),
      nombre: datos.nombre.trim(),
      precio: Number(Number(datos.precio).toFixed(2)),
      stock: Number(datos.stock),
      categoriaId: Number(datos.categoriaId),
      activo: datos.activo === 'on', // un checkbox sin marcar no viaja en el FormData
    };
  }

  formulario.codigo.addEventListener('input', () => {
    formulario.codigo.value = formulario.codigo.value.toUpperCase();
  });

  formulario.addEventListener('submit', async (evento) => {
    evento.preventDefault(); // tomamos el control: no se recarga la página
    if (!validarTodo()) {
      formulario.querySelector('.is-invalid')?.focus();
      return;
    }
    const id = formulario.id.value;
    const producto = leerProducto(formulario);

    // Regla de negocio: el código no se repite.
    const repetido = productos.some((p) => p.codigo === producto.codigo && p.id !== Number(id));
    if (repetido) {
      formulario.codigo.classList.add('is-invalid');
      formulario.codigo.parentElement.querySelector('.invalid-feedback').textContent = 'Ese código ya existe.';
      formulario.codigo.focus();
      return;
    }

    try {
      await UI.conCarga(botonGuardar, async () => {
        if (id) {
          const actualizado = await Api.actualizar('productos', id, producto);
          productos = productos.map((p) => (p.id === actualizado.id ? actualizado : p));
        } else {
          productos.push(await Api.crear('productos', producto));
        }
      });
      modal.hide();
      pintar();
      UI.avisar(id ? 'Producto actualizado.' : 'Producto registrado.');
    } catch (e) {
      UI.avisar(e.message, 'danger');
    }
  });

  document.getElementById('btn-reiniciar').addEventListener('click', () => {
    Api.reiniciar();
    cargar();
    UI.avisar('Datos semilla restaurados.', 'info');
  });

  cargar();
})();
