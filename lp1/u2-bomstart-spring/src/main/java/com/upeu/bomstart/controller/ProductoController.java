package com.upeu.bomstart.controller;

import com.upeu.bomstart.services.ProductoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * Controlador (la C de MVC): recibe la petición, pide los datos al servicio,
 * los pone en el Model y elige la vista. No sabe nada de SQL.
 */
@Controller
@RequestMapping("/productos")
public class ProductoController {

    private final ProductoService servicio;

    public ProductoController(ProductoService servicio) {
        this.servicio = servicio;
    }

    /** GET /productos → templates/productos/listar.html */
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("productos", servicio.listar());
        model.addAttribute("stockBajo", servicio.contarStockBajo());
        return "productos/listar";
    }
}
