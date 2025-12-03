package com.TalentoTechBackEndJavaSpringBoot.proyecto.service;

import com.TalentoTechBackEndJavaSpringBoot.proyecto.exception.InsufficientStockException;
import com.TalentoTechBackEndJavaSpringBoot.proyecto.model.CartItem;
import com.TalentoTechBackEndJavaSpringBoot.proyecto.model.Item;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    private ItemService itemService;

    /**
     * ¡ESTA ES LA ANOTACIÓN MÁS IMPORTANTE!
     * @Transactional asegura que todas las operaciones de base de datos dentro de este método
     * se ejecuten como una sola unidad. Si se lanza una excepción (como InsufficientStockException),
     * todos los cambios realizados (incluso los guardados) se desharán automáticamente (rollback).
     */
    @Transactional(rollbackFor = Exception.class) // Aseguramos rollback para cualquier excepción
    public void placeOrder(ShoppingCart shoppingCart) {

        List<CartItem> cartItems = shoppingCart.getItems();

        // 1. Re-validamos el stock ANTES de intentar descontar nada.
        // Esto previene que dos personas compren el último item al mismo tiempo (race condition).
        for (CartItem cartItem : cartItems) {
            Item itemInDb = itemService.getItem(cartItem.getItem().getId())
                    .orElseThrow(() -> new IllegalStateException("El producto con ID " + cartItem.getItem().getId() + " ya no existe."));

            if (cartItem.getQuantity() > itemInDb.getStock()) {
                // Si lanzamos esta excepción, @Transactional detendrá todo y hará rollback.
                throw new InsufficientStockException("Stock insuficiente para: " + itemInDb.getNombre() + ". Disponible: " + itemInDb.getStock());
            }
        }

        // 2. Si la validación de stock es exitosa, procedemos a descontar.
        // Como estamos en una transacción, estos cambios solo se confirmarán al final.
        for (CartItem cartItem : cartItems) {
            Item itemInDb = itemService.getItem(cartItem.getItem().getId()).get(); // Ya sabemos que existe
            int newStock = itemInDb.getStock() - cartItem.getQuantity();
            itemInDb.setStock(newStock);
            itemService.saveOrUpdate(itemInDb); // Guardamos el item con el stock actualizado
        }

        // 3. Si todo salió bien y no hubo excepciones, vaciamos el carrito.
        shoppingCart.clear();

        // Al final de este método, si no hubo errores, la transacción hace "commit"
        // y todos los cambios de stock se guardan permanentemente en la base de datos.
    }
}
