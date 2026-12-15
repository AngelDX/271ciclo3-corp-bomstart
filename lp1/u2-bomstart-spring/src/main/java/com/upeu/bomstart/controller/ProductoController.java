package com.upeu.bomstart.controller;

import com.upeu.bomstart.models.Producto;
import com.upeu.bomstart.services.ProductoService;
import com.upeu.bomstart.services.RecursoNoEncontradoException;
import com.upeu.bomstart.services.ReglaNegocioException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Controlador (la C de MVC): recibe la petición, pide los datos al servicio,
 * los pone en el Model y elige la vista. No sabe nada de SQL.
 *
 * Rutas del CRUD (S7):
 *   GET  /productos               listar
 *   GET  /productos/nuevo         formulario vacío
 *   GET  /productos/{id}/editar   formulario con los datos
 *   POST /productos/guardar       registra o actualiza  → redirige al listado
 *   POST /productos/{id}/eliminar elimina               → redirige al listado
 *
 * Patrón PRG (Post/Redirect/Get): después de un POST exitoso se redirige, así recargar
 * la página (F5) no vuelve a enviar el formulario.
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

    /** GET /productos/nuevo → formulario con un Producto vacío */
    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("producto", new Producto());
        return "productos/formulario";
    }

    /** GET /productos/{id}/editar → el mismo formulario, con los datos del producto */
    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Long id, Model model, RedirectAttributes flash) {
        try {
            model.addAttribute("producto", servicio.buscar(id));
            return "productos/formulario";
        } catch (RecursoNoEncontradoException e) {
            flash.addFlashAttribute("error", e.getMessage());
            return "redirect:/productos";
        }
    }

    /**
     * POST /productos/guardar. Spring llena el objeto Producto con los campos del formulario
     * (data binding: name="codigo" → setCodigo). Si hay id, es una edición.
     */
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute("producto") Producto producto, Model model, RedirectAttributes flash) {
        boolean esNuevo = producto.getId() == null;
        try {
            Producto guardado = servicio.guardar(producto);
            flash.addFlashAttribute("exito", (esNuevo ? "Producto registrado: " : "Producto actualizado: ") + guardado.getNombre());
            return "redirect:/productos";
        } catch (ReglaNegocioException e) {
            // Volvemos al formulario con lo que escribió el usuario y el mensaje de error
            model.addAttribute("error", e.getMessage());
            return "productos/formulario";
        } catch (RecursoNoEncontradoException e) {
            flash.addFlashAttribute("error", e.getMessage());
            return "redirect:/productos";
        }
    }

    /** POST /productos/{id}/eliminar. Nunca se elimina con GET: un enlace o un buscador podría dispararlo. */
    @PostMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
        try {
            String nombre = servicio.buscar(id).getNombre();
            servicio.eliminar(id);
            flash.addFlashAttribute("exito", "Producto eliminado: " + nombre);
        } catch (RecursoNoEncontradoException e) {
            flash.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/productos";
    }
}
