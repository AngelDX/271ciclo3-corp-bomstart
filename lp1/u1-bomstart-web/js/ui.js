/** Utilidades de interfaz compartidas por todas las páginas (S3-S4). */
const UI = {
  /** Formatea un número como soles: 24.9 -> "S/ 24.90". */
  soles(valor) {
    return new Intl.NumberFormat('es-PE', { style: 'currency', currency: 'PEN' }).format(valor);
  },

  /** Escapa texto antes de insertarlo con innerHTML (evita inyectar HTML). */
  escapar(texto) {
    const div = document.createElement('div');
    div.textContent = String(texto ?? '');
    return div.innerHTML;
  },

  /** Muestra un mensaje flotante (toast) de Bootstrap. tipo: success | danger | warning | info */
  avisar(mensaje, tipo = 'success') {
    let zona = document.getElementById('zona-avisos');
    if (!zona) {
      zona = document.createElement('div');
      zona.id = 'zona-avisos';
      zona.className = 'toast-container position-fixed bottom-0 end-0 p-3';
      document.body.append(zona);
    }
    const aviso = document.createElement('div');
    aviso.className = `toast align-items-center text-bg-${tipo} border-0`;
    aviso.setAttribute('role', tipo === 'danger' ? 'alert' : 'status');
    aviso.innerHTML = `<div class="d-flex"><div class="toast-body">${UI.escapar(mensaje)}</div>
      <button type="button" class="btn-close btn-close-white me-2 m-auto" data-bs-dismiss="toast" aria-label="Cerrar"></button></div>`;
    zona.append(aviso);
    const toast = new bootstrap.Toast(aviso, { delay: 3500 });
    aviso.addEventListener('hidden.bs.toast', () => aviso.remove());
    toast.show();
  },

  /** Pone un botón en estado "cargando" mientras se espera una promesa. */
  async conCarga(boton, tarea) {
    const textoOriginal = boton.innerHTML;
    boton.disabled = true;
    boton.innerHTML = '<span class="spinner-border spinner-border-sm" aria-hidden="true"></span> Guardando...';
    try {
      return await tarea();
    } finally {
      boton.disabled = false;
      boton.innerHTML = textoOriginal;
    }
  },
};
