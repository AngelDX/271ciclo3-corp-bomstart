package com.upeu.bomstart;

import com.upeu.bomstart.models.Categoria;
import com.upeu.bomstart.models.Producto;
import com.upeu.bomstart.services.CategoriaService;
import com.upeu.bomstart.services.ProductoService;
import com.upeu.bomstart.services.RecursoNoEncontradoException;
import com.upeu.bomstart.services.ReglaNegocioException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Pruebas que deben pasar con CUALQUIER implementación del DAO: es el contrato.
 * ProductoDaoJdbcTests y ProductoDaoJpaTests heredan estas pruebas y solo cambian
 * la propiedad bomstart.persistencia. Si las dos pasan, el servicio no nota la diferencia.
 *
 * @Transactional en una prueba: al terminar cada método se hace rollback,
 * así cada prueba empieza con los 8 productos de import.sql.
 */
@Transactional
abstract class ProductoServiceContrato {

    @Autowired
    ProductoService servicio;

    @Autowired
    CategoriaService categorias;

    private Producto nuevo(String codigo) {
        Producto p = new Producto();
        p.setCodigo(codigo);
        p.setNombre("Fideos tallarín 500 g");
        p.setPrecio(new BigDecimal("3.80"));
        p.setStock(25);
        p.setActivo(true);
        p.setCategoria(new Categoria(1L)); // S9: del formulario llega solo el id
        return p;
    }

    // ---------------------------------------------------------------- consultas (S6)

    @Test
    void listaLosProductosDeImportSqlOrdenadosPorNombre() {
        assertThat(servicio.listar()).hasSize(8);
        assertThat(servicio.listar().get(0).getNombre()).isEqualTo("Aceite vegetal 1 L");
    }

    @Test
    void cuentaActivosYStockBajo() {
        assertThat(servicio.contar()).isEqualTo(8);
        assertThat(servicio.contarActivos()).isEqualTo(7);
        assertThat(servicio.contarStockBajo()).isEqualTo(3);
    }

    // ---------------------------------------------------------------- CRUD (S7)

    @Test
    void registraUnProductoNuevoConIdYFecha() {
        Producto guardado = servicio.guardar(nuevo(" abr-009 "));

        assertThat(guardado.getId()).isNotNull();
        assertThat(guardado.getCodigo()).isEqualTo("ABR-009");          // normalizado
        assertThat(guardado.getCreado()).isEqualTo(LocalDate.now());    // lo pone el sistema
        assertThat(servicio.contar()).isEqualTo(9);
        assertThat(servicio.buscar(guardado.getId()).getNombre()).isEqualTo("Fideos tallarín 500 g");
    }

    @Test
    void rechazaUnCodigoRepetido() {
        assertThatThrownBy(() -> servicio.guardar(nuevo("ABR-001")))
                .isInstanceOf(ReglaNegocioException.class)
                .hasMessageContaining("ABR-001");
        assertThat(servicio.contar()).isEqualTo(8);
    }

    @Test
    void actualizaSinCambiarLaFechaDeRegistro() {
        Producto p = servicio.listar().get(0);
        LocalDate creado = p.getCreado();

        Producto cambios = nuevo(p.getCodigo());   // mismo código: es el suyo, no es repetido
        cambios.setId(p.getId());
        cambios.setNombre("Aceite vegetal 900 ml");
        cambios.setCreado(LocalDate.of(2000, 1, 1)); // aunque lo intenten, no se cambia
        servicio.guardar(cambios);

        Producto leido = servicio.buscar(p.getId());
        assertThat(leido.getNombre()).isEqualTo("Aceite vegetal 900 ml");
        assertThat(leido.getStock()).isEqualTo(25);
        assertThat(leido.getCreado()).isEqualTo(creado);
        assertThat(servicio.contar()).isEqualTo(8);
    }

    @Test
    void alEditarNoPuedeUsarElCodigoDeOtro() {
        Producto p = servicio.listar().get(0);
        Producto cambios = nuevo("ABR-002"); // código de otro producto
        cambios.setId(p.getId());

        assertThatThrownBy(() -> servicio.guardar(cambios)).isInstanceOf(ReglaNegocioException.class);
    }

    @Test
    void eliminaUnProducto() {
        Long id = servicio.listar().get(0).getId();
        servicio.eliminar(id);

        assertThat(servicio.contar()).isEqualTo(7);
        assertThatThrownBy(() -> servicio.buscar(id)).isInstanceOf(RecursoNoEncontradoException.class);
    }

    // ---------------------------------------------------------------- objetos relacionados (S9)

    @Test
    void cadaProductoTraeSuCategoria() {
        Producto aceite = servicio.listar().get(0);
        assertThat(aceite.getCategoria().getNombre()).isEqualTo("Abarrotes");
        assertThat(servicio.listarPorCategoria(3L)).extracting(Producto::getCodigo).containsExactly("LAC-001", "LAC-002");
    }

    @Test
    void elServicioCargaLaCategoriaCompletaAlGuardar() {
        Producto guardado = servicio.guardar(nuevo("ABR-010"));
        assertThat(guardado.getCategoria().getNombre()).isEqualTo("Abarrotes");
    }

    @Test
    void rechazaUnProductoSinCategoriaOConCategoriaInexistente() {
        Producto sin = nuevo("ABR-011");
        sin.setCategoria(new Categoria());
        assertThatThrownBy(() -> servicio.guardar(sin)).isInstanceOf(ReglaNegocioException.class).hasMessageContaining("Elige");

        Producto otra = nuevo("ABR-012");
        otra.setCategoria(new Categoria(99L));
        assertThatThrownBy(() -> servicio.guardar(otra)).isInstanceOf(ReglaNegocioException.class).hasMessageContaining("ya no existe");
    }

    @Test
    void noEliminaUnaCategoriaConProductosPeroSiUnaVacia() {
        assertThatThrownBy(() -> categorias.eliminar(1L))
                .isInstanceOf(ReglaNegocioException.class).hasMessageContaining("tiene 3 productos");
        categorias.eliminar(5L); // Snacks no tiene productos
        assertThat(categorias.listar()).hasSize(4);
    }

    @Test
    void elNombreDeCategoriaEsUnicoSinImportarMayusculas() {
        Categoria c = new Categoria();
        c.setNombre("bebidas");
        assertThatThrownBy(() -> categorias.guardar(c)).isInstanceOf(ReglaNegocioException.class);
    }

    @Test
    void avisaCuandoNoExiste() {
        assertThatThrownBy(() -> servicio.buscar(999L)).isInstanceOf(RecursoNoEncontradoException.class);
        assertThatThrownBy(() -> servicio.eliminar(999L)).isInstanceOf(RecursoNoEncontradoException.class);
    }
}
