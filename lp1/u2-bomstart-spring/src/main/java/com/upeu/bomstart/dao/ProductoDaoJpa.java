package com.upeu.bomstart.dao;

import com.upeu.bomstart.models.Producto;
import com.upeu.bomstart.repository.ProductoRepository;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * DAO con ORM: JPA/Hibernate a través del repositorio de Spring Data.
 * No escribimos SQL: Hibernate lo genera a partir de la entidad y de los nombres de los métodos.
 *
 * Es la implementación por defecto (bomstart.persistencia=jpa o sin la propiedad).
 */
@Repository
@ConditionalOnProperty(name = "bomstart.persistencia", havingValue = "jpa", matchIfMissing = true)
public class ProductoDaoJpa implements ProductoDao {

    private final ProductoRepository repositorio;

    public ProductoDaoJpa(ProductoRepository repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public List<Producto> listar() {
        return repositorio.findAll(Sort.by("nombre"));
    }

    @Override
    public long contar() {
        return repositorio.count();
    }

    @Override
    public long contarActivos() {
        return repositorio.countByActivoTrue();
    }

    @Override
    public long contarStockBajo(int limite) {
        return repositorio.countByStockLessThan(limite);
    }
}
