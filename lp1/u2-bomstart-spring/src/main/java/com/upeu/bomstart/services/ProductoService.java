package com.upeu.bomstart.services;

import com.upeu.bomstart.models.Producto;

import java.util.List;

/**
 * Servicio: aquí viven las reglas de negocio. El controlador depende de esta interfaz,
 * no de la implementación ni del repositorio.
 */
public interface ProductoService {

    List<Producto> listar();

    long contar();

    long contarActivos();

    long contarStockBajo();
}
