package com.upeu.bomstart.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Modelo (la M de MVC). Es la misma entidad Producto de POO y del JSON de la Unidad 1,
 * ahora mapeada a la tabla "productos" con JPA.
 *
 * Lombok genera getters, setters y el constructor vacío al compilar.
 * En entidades JPA se evita @Data: su equals/hashCode puede causar problemas con Hibernate.
 */
@Entity
@Table(name = "productos")
@Getter
@Setter
@NoArgsConstructor
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // AUTO_INCREMENT en MySQL
    private Long id;

    @Column(nullable = false, unique = true, length = 7)
    private String codigo;

    @Column(nullable = false, length = 60)
    private String nombre;

    @Column(length = 150)
    private String descripcion;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precio;

    @Column(nullable = false)
    private Integer stock;

    @Column(nullable = false)
    private Boolean activo = true;

    private LocalDate creado;

    /** Regla de negocio pequeña: el stock está bajo si hay menos de 5 unidades. */
    public boolean isStockBajo() {
        return stock != null && stock < 5;
    }
}
