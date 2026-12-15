package com.upeu.bomstart.services;

import com.upeu.bomstart.dao.ProductoDao;
import com.upeu.bomstart.models.Producto;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Implementación del servicio. Spring la crea (es un "bean") y le inyecta el DAO por el
 * constructor: inversión de control. El servicio no sabe si el DAO usa JDBC o JPA.
 */
@Service
@Transactional(readOnly = true)
public class ProductoServiceImpl implements ProductoService {

    /** Regla de negocio: menos de 5 unidades es stock bajo. */
    private static final int STOCK_MINIMO = 5;

    private final ProductoDao dao;

    public ProductoServiceImpl(ProductoDao dao) {
        this.dao = dao;
    }

    @Override
    public List<Producto> listar() {
        return dao.listar();
    }

    @Override
    public long contar() {
        return dao.contar();
    }

    @Override
    public long contarActivos() {
        return dao.contarActivos();
    }

    @Override
    public long contarStockBajo() {
        return dao.contarStockBajo(STOCK_MINIMO);
    }
}
