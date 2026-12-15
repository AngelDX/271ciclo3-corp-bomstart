package com.upeu.bomstart;

import com.upeu.bomstart.services.ProductoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Arranca la aplicación con el perfil demo (H2 en memoria, no necesita MySQL)
 * y el DAO Jdbc. ProductoDaoJpaTests hace lo mismo con la otra implementación:
 * las dos deben dar el mismo resultado.
 */
@SpringBootTest(properties = "bomstart.persistencia=jdbc")
@ActiveProfiles("demo")
class ProductoDaoJdbcTests {

    @Autowired
    ProductoService servicio;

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
}
