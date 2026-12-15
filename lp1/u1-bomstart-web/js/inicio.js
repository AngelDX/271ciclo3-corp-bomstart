/** Página Inicio: indicadores calculados a partir de los datos (S3). */
(async function () {
  await window.plantillasListas;
  const [productos, categorias] = await Promise.all([Api.listar('productos'), Api.listar('categorias')]);
  const activos = productos.filter((p) => p.activo);
  const stockBajo = productos.filter((p) => p.stock < 5);
  const inventario = productos.reduce((s, p) => s + p.precio * p.stock, 0);

  const indicadores = [
    { icono: 'box-seam', valor: activos.length, texto: 'productos activos' },
    { icono: 'tags', valor: categorias.length, texto: 'categorías' },
    { icono: 'exclamation-triangle', valor: stockBajo.length, texto: 'con stock bajo' },
    { icono: 'cash-coin', valor: UI.soles(inventario), texto: 'valor del inventario' },
  ];
  document.getElementById('indicadores').innerHTML = indicadores.map((i) => `
    <div class="col-6 col-lg-3">
      <div class="card indicador h-100"><div class="card-body">
        <i class="bi bi-${i.icono} fs-3 text-bom" aria-hidden="true"></i>
        <div class="fs-4 fw-bold mt-1">${i.valor}</div>
        <div class="small text-secondary">${i.texto}</div>
      </div></div>
    </div>`).join('');

  document.getElementById('lista-stock-bajo').innerHTML = stockBajo.length
    ? stockBajo.map((p) => `<li class="list-group-item d-flex justify-content-between"><span>${UI.escapar(p.nombre)}</span><span class="badge text-bg-danger">${p.stock}</span></li>`).join('')
    : '<li class="list-group-item text-secondary">Todo el inventario está sobre el mínimo.</li>';
})();
