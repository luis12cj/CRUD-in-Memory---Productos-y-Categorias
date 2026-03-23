package com.upiiz.tienda.services;

import com.upiiz.tienda.models.Categoria;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class CategoriaService {
    private List<Categoria> categorias = new ArrayList<>();
    private Long idCounter = 1L;

    public CategoriaService() {
        // Precargamos algunas categorías para que aparezcan en el select de productos
        guardar(new Categoria(null, "Deportes", "Artículos deportivos"));
        guardar(new Categoria(null, "Bebidas", "Todo tipo de bebidas"));
        guardar(new Categoria(null, "Cultura", "Libros, música, etc."));
    }

    public List<Categoria> obtenerTodas() { return categorias; }

    public Categoria obtenerPorId(Long id) {
        return categorias.stream().filter(c -> c.getId().equals(id)).findFirst().orElse(null);
    }

    public void guardar(Categoria categoria) {
        categoria.setId(idCounter++);
        categorias.add(categoria);
    }

    public void actualizar(Categoria categoria) {
        for (int i = 0; i < categorias.size(); i++) {
            if (categorias.get(i).getId().equals(categoria.getId())) {
                categorias.set(i, categoria);
                return;
            }
        }
    }

    public void eliminar(Long id) {
        categorias.removeIf(c -> c.getId().equals(id));
    }
}