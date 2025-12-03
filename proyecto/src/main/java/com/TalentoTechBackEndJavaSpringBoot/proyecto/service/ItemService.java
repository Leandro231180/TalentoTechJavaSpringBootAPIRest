package com.TalentoTechBackEndJavaSpringBoot.proyecto.service;

import com.TalentoTechBackEndJavaSpringBoot.proyecto.model.Item;
import com.TalentoTechBackEndJavaSpringBoot.proyecto.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ItemService {

    @Autowired
    private ItemRepository itemRepository;

    // Obtener todos
    public List<Item> getItems() {
        return itemRepository.findAll();
    }

    // Obtener por ID
    public Optional<Item> getItem(Long id) {
        return itemRepository.findById(id);
    }

    // Guardar o Crear
    public Item saveOrUpdate(Item item) {
        return itemRepository.save(item);
    }

    // Eliminar
    public void delete(Long id) {
        itemRepository.deleteById(id);
    }

    // =======================================================
    // MÉTODO AÑADIDO PARA LA BÚSQUEDA
    // =======================================================
    /**
     * Busca en el repositorio todos los items cuyo nombre contenga la cadena de texto (query).
     * La búsqueda no distingue entre mayúsculas y minúsculas.
     * @param query El texto a buscar en el nombre de los productos.
     * @return Una lista de Items que coinciden con el criterio de búsqueda.
     */
    public List<Item> searchByName(String query) {
        // Llama al método que definimos en la interfaz ItemRepository
        return itemRepository.findByNombreContainingIgnoreCase(query);
    }
}