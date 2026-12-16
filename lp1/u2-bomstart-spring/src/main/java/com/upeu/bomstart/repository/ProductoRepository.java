package com.upeu.bomstart.repository;

import com.upeu.bomstart.models.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Repositorio de Spring Data JPA. Al extender JpaRepository ya tenemos findAll, findById,
 * save, deleteById, count... Spring crea la implementación al arrancar.
 *
 * Los métodos de abajo son consultas derivadas: Spring lee el nombre del método y genera el SQL.
 */
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    long countByStockLessThan(Integer limite);

    long countByActivoTrue();

    /** SELECT COUNT(*) > 0 ... WHERE codigo = ? */
    boolean existsByCodigo(String codigo);

    /** SELECT COUNT(*) > 0 ... WHERE codigo = ? AND id <> ?  (al editar) */
    boolean existsByCodigoAndIdNot(String codigo, Long id);

    /** S9: navega la asociación: ... WHERE p.categoria.id = ? ORDER BY p.nombre */
    List<Producto> findByCategoriaIdOrderByNombre(Long categoriaId);

    /** S9: SELECT COUNT(*) ... WHERE categoria_id = ? */
    long countByCategoriaId(Long categoriaId);
}
