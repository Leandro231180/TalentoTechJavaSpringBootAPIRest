package com.TalentoTechBackEndJavaSpringBoot.proyecto.controller;

import com.TalentoTechBackEndJavaSpringBoot.proyecto.dto.ShoppingCartDTO;
import com.TalentoTechBackEndJavaSpringBoot.proyecto.service.OrderService;
import com.TalentoTechBackEndJavaSpringBoot.proyecto.service.ShoppingCart;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
public class OrderController {


    @Autowired
    private ShoppingCart shoppingCart;


    @Autowired
    private OrderService orderService;


    @PostMapping("/checkout")
    public ResponseEntity<ShoppingCartDTO> checkout() {

        orderService.placeOrder(shoppingCart);


        ShoppingCartDTO emptyCartDTO = new ShoppingCartDTO(shoppingCart.getItems(), shoppingCart.getTotal());


        return ResponseEntity.ok(emptyCartDTO);
    }
}