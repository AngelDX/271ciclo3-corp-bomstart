package com.upeu.bomstart.dao;

import com.upeu.bomstart.models.Producto;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.util.List;

/**
 * DAO con JDBC (conexión nativa). Escribimos el SQL y convertimos cada fila del ResultSet
 * en un objeto Producto con un RowMapper. Control total del SQL; más código.
 *
 * Se activa con: bomstart.persistencia=jdbc
 */
@Repository
@ConditionalOnProperty(name = "bomstart.persistencia", havingValue = "jdbc")
public class ProductoDaoJdbc implements ProductoDao {

    private static final String COLUMNAS = "id, codigo, nombre, descripcion, precio, stock, activo, creado";

    /** Convierte una fila de la tabla "productos" en un objeto Producto. */
    private static final RowMapper<Producto> MAPEADOR = (fila, numero) -> {
        Producto p = new Producto();
        p.setId(fila.getLong("id"));
        p.setCodigo(fila.getString("codigo"));
        p.setNombre(fila.getString("nombre"));
        p.setDescripcion(fila.getString("descripcion"));
        p.setPrecio(fila.getBigDecimal("precio"));
        p.setStock(fila.getInt("stock"));
        p.setActivo(fila.getBoolean("activo"));
        Date creado = fila.getDate("creado");
        p.setCreado(creado != null ? creado.toLocalDate() : null);
        return p;
    };

    private final JdbcTemplate jdbc;

    public ProductoDaoJdbc(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public List<Producto> listar() {
        return jdbc.query("SELECT " + COLUMNAS + " FROM productos ORDER BY nombre", MAPEADOR);
    }

    @Override
    public long contar() {
        Long total = jdbc.queryForObject("SELECT COUNT(*) FROM productos", Long.class);
        return total != null ? total : 0;
    }

    @Override
    public long contarActivos() {
        Long total = jdbc.queryForObject("SELECT COUNT(*) FROM productos WHERE activo = TRUE", Long.class);
        return total != null ? total : 0;
    }

    @Override
    public long contarStockBajo(int limite) {
        // El ? es un parámetro: JDBC lo envía aparte del SQL (evita inyección SQL)
        Long total = jdbc.queryForObject("SELECT COUNT(*) FROM productos WHERE stock < ?", Long.class, limite);
        return total != null ? total : 0;
    }
}
