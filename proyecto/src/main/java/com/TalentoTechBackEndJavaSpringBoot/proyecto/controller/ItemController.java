package com.TalentoTechBackEndJavaSpringBoot.proyecto.controller;

import com.TalentoTechBackEndJavaSpringBoot.proyecto.model.Item;
import com.TalentoTechBackEndJavaSpringBoot.proyecto.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path = "api/items") // La ruta base para todos los endpoints en este controlador
public class ItemController {

    @Autowired
    private ItemService itemService;

    // 1. GET - Listar todos los items
    // Ruta: GET /api/items
    @GetMapping
    public List<Item> getAll() {
        return itemService.getItems();
    }

    // 2. GET - Obtener un item por ID
    // Ruta: GET /api/items/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Item> getById(@PathVariable Long id) {
        Optional<Item> item = itemService.getItem(id);
        return item.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // 3. POST - Crea un nuevo item
    // Ruta: POST /api/items
    @PostMapping
    public ResponseEntity<Item> create(@RequestBody Item item) {
        Item newItem = itemService.saveOrUpdate(item);
        return ResponseEntity.ok(newItem);
    }

    // 4. PUT - Actualiza un item existente
    // Ruta: PUT /api/items/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Item> update(@PathVariable Long id, @RequestBody Item itemDetails) {
        Optional<Item> optionalItem = itemService.getItem(id);

        if (optionalItem.isPresent()) {
            Item existingItem = optionalItem.get();
            existingItem.setNombre(itemDetails.getNombre());
            existingItem.setDescripcion(itemDetails.getDescripcion());
            existingItem.setPrecio(itemDetails.getPrecio());
            existingItem.setStock(itemDetails.getStock());
            existingItem.setImageUrl(itemDetails.getImageUrl());

            Item updatedItem = itemService.saveOrUpdate(existingItem);
            return ResponseEntity.ok(updatedItem);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // 5. DELETE - Borrar un item
    // Ruta: DELETE /api/items/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        Optional<Item> item = itemService.getItem(id);
        if (item.isPresent()) {
            itemService.delete(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // 6. GET - Busca items por nombre (NUEVO)
    // Ruta: GET /api/items/buscar?query=texto_a_buscar
    @GetMapping("/buscar")
    public List<Item> searchItems(@RequestParam("query") String query) {
        // Este método ahora existirá en tu ItemService
        return itemService.searchByName(query);
    }
}