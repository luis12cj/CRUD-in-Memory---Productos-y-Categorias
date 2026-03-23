package com.upiiz.tienda.controllers;

import com.upiiz.tienda.dto.ProductoDto;
import com.upiiz.tienda.models.Producto;
import com.upiiz.tienda.services.CategoriaService;
import com.upiiz.tienda.services.ProductoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/productos")
public class ProductoController {
    private final ProductoService productoService;
    private final CategoriaService categoriaService; // Necesario para el menú desplegable

    public ProductoController(ProductoService productoService, CategoriaService categoriaService) {
        this.productoService = productoService;
        this.categoriaService = categoriaService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("productos", productoService.obtenerTodos());
        return "listado-productos";
    }

    @GetMapping("/agregar")
    public String mostrarAgregar(Model model) {
        model.addAttribute("producto", new ProductoDto());
        model.addAttribute("categorias", categoriaService.obtenerTodas()); // Mandamos las categorías a la vista
        return "formulario-agregar-producto";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute ProductoDto dto) {
        productoService.guardar(new Producto(null, dto.getNombre(), dto.getPrecio(), dto.getCategoria()));
        return "redirect:/productos";
    }

    @GetMapping("/actualizar/{id}")
    public String mostrarActualizar(@PathVariable Long id, Model model) {
        Producto prod = productoService.obtenerPorId(id);
        if (prod != null) {
            ProductoDto dto = new ProductoDto();
            dto.setId(prod.getId()); dto.setNombre(prod.getNombre()); dto.setPrecio(prod.getPrecio()); dto.setCategoria(prod.getCategoria());
            model.addAttribute("producto", dto);
            model.addAttribute("categorias", categoriaService.obtenerTodas());
            return "formulario-actualizar-producto";
        }
        return "redirect:/productos";
    }

    @PostMapping("/actualizar")
    public String actualizar(@ModelAttribute ProductoDto dto) {
        productoService.actualizar(new Producto(dto.getId(), dto.getNombre(), dto.getPrecio(), dto.getCategoria()));
        return "redirect:/productos";
    }

    @GetMapping("/eliminar/{id}")
    public String mostrarEliminar(@PathVariable Long id, Model model) {
        Producto prod = productoService.obtenerPorId(id);
        if (prod != null) {
            model.addAttribute("producto", prod);
            return "formulario-eliminar-producto";
        }
        return "redirect:/productos";
    }

    @PostMapping("/borrar/{id}")
    public String borrar(@PathVariable Long id) {
        productoService.eliminar(id);
        return "redirect:/productos";
    }
}