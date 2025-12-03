package com.TalentoTechBackEndJavaSpringBoot.proyecto.controller;


import com.TalentoTechBackEndJavaSpringBoot.proyecto.dto.ShoppingCartDTO;
import com.TalentoTechBackEndJavaSpringBoot.proyecto.model.Item;
import com.TalentoTechBackEndJavaSpringBoot.proyecto.service.ItemService;
import com.TalentoTechBackEndJavaSpringBoot.proyecto.service.ShoppingCart;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController

@RequestMapping("/api/carrito")
public class CarritoController {


    @Autowired
    private ShoppingCart shoppingCart;

    @Autowired
    private ItemService itemService;



    @PostMapping("/{carritoId}/productos")
    public ResponseEntity<ShoppingCartDTO> agregarProductoAlCarrito(
            @PathVariable Long carritoId,
            @RequestParam Long productoId,
            @RequestParam int cantidad) {

        // 1. Busca el producto en la base de datos para asegurar que existe y tener sus datos actualizados
        Item item = itemService.getItem(productoId) // getItem() es un ejemplo, usa el nombre de tu método
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con id: " + productoId));

        // 2. Llama al método addItem del carrito de la sesión actual
        shoppingCart.addItem(item, cantidad);

        // 3. Crea un DTO (Data Transfer Object) para enviar una respuesta limpia al frontend
        ShoppingCartDTO cartDTO = new ShoppingCartDTO(shoppingCart.getItems(), shoppingCart.getTotal());

        // 4. Devuelve el estado actualizado del carrito

        return ResponseEntity.ok(cartDTO);
    }


    @GetMapping("/{carritoId}")
    public ResponseEntity<ShoppingCartDTO> obtenerCarrito(@PathVariable Long carritoId) {
        ShoppingCartDTO cartDTO = new ShoppingCartDTO(shoppingCart.getItems(), shoppingCart.getTotal());
        return ResponseEntity.ok(cartDTO);
    }
}