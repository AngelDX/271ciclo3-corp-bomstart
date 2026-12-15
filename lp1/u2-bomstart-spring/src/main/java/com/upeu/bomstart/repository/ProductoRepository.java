package com.upeu.bomstart.repository;

import com.upeu.bomstart.models.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio: acceso a datos. Al extender JpaRepository, Spring Data genera en tiempo de
 * ejecución findAll, findById, save, deleteById, count... sin escribir SQL.
 *
 * Los métodos declarados aquí son "consultas derivadas": Spring arma el SQL a partir del nombre.
 */
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    /** SELECT COUNT(*) FROM productos WHERE stock < ? */
    long countByStockLessThan(Integer limite);

    /** SELECT COUNT(*) FROM productos WHERE activo = true */
    long countByActivoTrue();
}
