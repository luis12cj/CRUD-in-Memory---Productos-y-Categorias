package com.upiiz.tienda.controllers;

import com.upiiz.tienda.dto.CategoriaDto;
import com.upiiz.tienda.models.Categoria;
import com.upiiz.tienda.services.CategoriaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/categorias")
public class CategoriaController {
    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) { this.categoriaService = categoriaService; }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("categorias", categoriaService.obtenerTodas());
        return "listado-categorias";
    }

    @GetMapping("/agregar")
    public String mostrarAgregar(Model model) {
        model.addAttribute("categoria", new CategoriaDto());
        return "formulario-agregar-categoria";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute CategoriaDto dto) {
        categoriaService.guardar(new Categoria(null, dto.getNombre(), dto.getDescripcion()));
        return "redirect:/categorias";
    }

    @GetMapping("/actualizar/{id}")
    public String mostrarActualizar(@PathVariable Long id, Model model) {
        Categoria cat = categoriaService.obtenerPorId(id);
        if (cat != null) {
            CategoriaDto dto = new CategoriaDto();
            dto.setId(cat.getId()); dto.setNombre(cat.getNombre()); dto.setDescripcion(cat.getDescripcion());
            model.addAttribute("categoria", dto);
            return "formulario-actualizar-categoria";
        }
        return "redirect:/categorias";
    }

    @PostMapping("/actualizar")
    public String actualizar(@ModelAttribute CategoriaDto dto) {
        categoriaService.actualizar(new Categoria(dto.getId(), dto.getNombre(), dto.getDescripcion()));
        return "redirect:/categorias";
    }

    @GetMapping("/eliminar/{id}")
    public String mostrarEliminar(@PathVariable Long id, Model model) {
        Categoria cat = categoriaService.obtenerPorId(id);
        if (cat != null) {
            model.addAttribute("categoria", cat);
            return "formulario-eliminar-categoria";
        }
        return "redirect:/categorias";
    }

    @PostMapping("/borrar/{id}")
    public String borrar(@PathVariable Long id) {
        categoriaService.eliminar(id);
        return "redirect:/categorias";
    }
}