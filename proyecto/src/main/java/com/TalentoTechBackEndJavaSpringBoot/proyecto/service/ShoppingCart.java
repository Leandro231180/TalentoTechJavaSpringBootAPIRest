// Ruta: src/.../proyecto/service/ShoppingCart.java
package com.TalentoTechBackEndJavaSpringBoot.proyecto.service;

import com.TalentoTechBackEndJavaSpringBoot.proyecto.model.CartItem;
import com.TalentoTechBackEndJavaSpringBoot.proyecto.model.Item;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// IMPORTANTE: Esta clase NO LLEVA anotaciones @Component ni @SessionScope
// porque tu clase AppConfig.java ya se encarga de crearla y gestionarla.
public class ShoppingCart implements Serializable {

    // La lista se inicializa aquí para asegurar que nunca sea nula.
    private final List<CartItem> items = new ArrayList<>();

    /**
     * Versión corregida y con logs del método addItem.
     * Esta es la lógica que soluciona el problema.
     */
    public void addItem(Item item, int quantityToAdd) {
        // --- LOGS DE DEPURACIÓN EN LA CONSOLA DEL SERVIDOR (IDE) ---
        System.out.println("\n--- [LOGICA DEL CARRITO] ---");
        System.out.println("-> Método addItem ejecutado.");
        System.out.println("-> Producto a agregar: " + item.getNombre() + " (ID: " + item.getId() + ")");
        System.out.println("-> Cantidad a agregar: " + quantityToAdd);
        System.out.println("-> Items en el carrito ANTES: " + this.items.size());
        // -----------------------------------------------------------

        // Paso 1: Buscar si el producto ya existe en el carrito
        CartItem existingCartItem = null;
        for (CartItem cartItem : this.items) {
            // Comparamos los IDs de los productos usando .equals(), que es la forma correcta.
            if (cartItem.getItem().getId().equals(item.getId())) {
                existingCartItem = cartItem;
                break; // Lo encontramos, no hace falta seguir buscando
            }
        }

        // Paso 2: Decidir si actualizar la cantidad o añadir un nuevo item
        if (existingCartItem != null) {
            // El item ya estaba en el carrito, así que actualizamos su cantidad
            System.out.println("-> El producto ya existe. Actualizando cantidad.");
            int newQuantity = existingCartItem.getQuantity() + quantityToAdd;
            existingCartItem.setQuantity(newQuantity);
        } else {
            // El item es nuevo, así que lo añadimos a la lista
            System.out.println("-> Producto nuevo. Creando y añadiendo a la lista del carrito.");
            this.items.add(new CartItem(item, quantityToAdd)); // Esta es la línea clave
        }

        System.out.println("-> Items en el carrito DESPUÉS: " + this.items.size());
        System.out.println("--- [FIN LOGICA DEL CARRITO] ---\n");
    }

    /**
     * Limpia todos los items del carrito.
     */
    public void clear() {
        this.items.clear();
    }

    /**
     * Devuelve la lista de items en el carrito.
     */
    public List<CartItem> getItems() {
        return this.items;
    }

    /**
     * Calcula y devuelve el precio total del carrito.
     */
    public double getTotal() {
        return this.items.stream()
                .mapToDouble(CartItem::getSubtotal) // Asume que CartItem tiene un método getSubtotal()
                .sum();
    }
}