package com.TalentoTechBackEndJavaSpringBoot.proyecto.controller;

import com.TalentoTechBackEndJavaSpringBoot.proyecto.dto.ShoppingCartDTO; // Importante
import com.TalentoTechBackEndJavaSpringBoot.proyecto.model.Item;
import com.TalentoTechBackEndJavaSpringBoot.proyecto.service.ItemService;
import com.TalentoTechBackEndJavaSpringBoot.proyecto.service.ShoppingCart;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@RestController
@RequestMapping("/api/cart")
public class ShoppingCartController {

    @Autowired
    private ShoppingCart shoppingCart;

    @Autowired
    private ItemService itemService;

    @PostMapping("/add/{itemId}")
    public ResponseEntity<ShoppingCartDTO> addItemToCart(@PathVariable Long itemId, @RequestParam(defaultValue = "1") int quantity) {
        Optional<Item> optionalItem = itemService.getItem(itemId);
        if (optionalItem.isPresent()) {
            shoppingCart.addItem(optionalItem.get(), quantity);
            ShoppingCartDTO cartDTO = new ShoppingCartDTO(shoppingCart.getItems(), shoppingCart.getTotal());
            return ResponseEntity.ok(cartDTO);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping
    public ShoppingCartDTO getCart() {
        return new ShoppingCartDTO(shoppingCart.getItems(), shoppingCart.getTotal());
    }
}