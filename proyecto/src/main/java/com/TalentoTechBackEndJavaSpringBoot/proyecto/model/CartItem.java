package com.TalentoTechBackEndJavaSpringBoot.proyecto.model;


public class CartItem {
    private Item item;
    private int quantity;

    // Constructores
    public CartItem(Item item, int quantity) {
        this.item = item;
        this.quantity = quantity;
    }

    // Getters y Setters
    public Item getItem() { return item; }
    public void setItem(Item item) { this.item = item; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    // Método para calcula el subtotal
    public double getSubtotal() {
        return item.getPrecio() * quantity;
    }
}