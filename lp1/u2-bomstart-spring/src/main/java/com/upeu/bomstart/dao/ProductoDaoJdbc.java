package com.upeu.bomstart.dao;

import com.upeu.bomstart.models.Producto;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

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

    /** Arma el INSERT y nos devuelve el id que generó AUTO_INCREMENT. */
    private final SimpleJdbcInsert insertar;

    public ProductoDaoJdbc(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
        this.insertar = new SimpleJdbcInsert(jdbc)
                .withTableName("productos")
                .usingColumns("codigo", "nombre", "descripcion", "precio", "stock", "activo", "creado")
                .usingGeneratedKeyColumns("id");
    }

    // ---------------------------------------------------------------- consultas (S6)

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

    // ---------------------------------------------------------------- CRUD (S7)

    @Override
    public Optional<Producto> buscarPorId(Long id) {
        // query devuelve una lista (vacía si no hay fila); así evitamos la excepción de queryForObject
        List<Producto> filas = jdbc.query("SELECT " + COLUMNAS + " FROM productos WHERE id = ?", MAPEADOR, id);
        return filas.stream().findFirst();
    }

    @Override
    public boolean existeCodigo(String codigo, Long excluirId) {
        Long total = (excluirId == null)
                ? jdbc.queryForObject("SELECT COUNT(*) FROM productos WHERE codigo = ?", Long.class, codigo)
                : jdbc.queryForObject("SELECT COUNT(*) FROM productos WHERE codigo = ? AND id <> ?", Long.class, codigo, excluirId);
        return total != null && total > 0;
    }

    @Override
    public Producto guardar(Producto p) {
        if (p.getId() == null) {
            // INSERT: SimpleJdbcInsert arma "INSERT INTO productos (...) VALUES (?, ?, ...)"
            Map<String, Object> valores = new HashMap<>();
            valores.put("codigo", p.getCodigo());
            valores.put("nombre", p.getNombre());
            valores.put("descripcion", p.getDescripcion());
            valores.put("precio", p.getPrecio());
            valores.put("stock", p.getStock());
            valores.put("activo", p.getActivo());
            valores.put("creado", p.getCreado() != null ? Date.valueOf(p.getCreado()) : null);
            Number id = insertar.executeAndReturnKey(valores);
            p.setId(id.longValue());
        } else {
            // UPDATE: no se cambia la fecha de registro
            jdbc.update("""
                    UPDATE productos
                       SET codigo = ?, nombre = ?, descripcion = ?, precio = ?, stock = ?, activo = ?
                     WHERE id = ?""",
                    p.getCodigo(), p.getNombre(), p.getDescripcion(), p.getPrecio(),
                    p.getStock(), p.getActivo(), p.getId());
        }
        return p;
    }

    @Override
    public void eliminar(Long id) {
        jdbc.update("DELETE FROM productos WHERE id = ?", id);
    }
}
