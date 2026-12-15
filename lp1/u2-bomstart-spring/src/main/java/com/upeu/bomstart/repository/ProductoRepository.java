package com.upeu.bomstart.repository;

import com.upeu.bomstart.models.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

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
}
