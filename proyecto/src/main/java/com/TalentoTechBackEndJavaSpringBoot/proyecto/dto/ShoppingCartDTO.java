package com.TalentoTechBackEndJavaSpringBoot.proyecto.dto;

import com.TalentoTechBackEndJavaSpringBoot.proyecto.model.CartItem;
import java.util.List;

public class ShoppingCartDTO {
    private List<CartItem> items;
    private double total;

    public ShoppingCartDTO(List<CartItem> items, double total) {
        this.items = items;
        this.total = total;
    }
    // Getters y Setters...
    public List<CartItem> getItems() { return items; }
    public void setItems(List<CartItem> items) { this.items = items; }
    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }
}