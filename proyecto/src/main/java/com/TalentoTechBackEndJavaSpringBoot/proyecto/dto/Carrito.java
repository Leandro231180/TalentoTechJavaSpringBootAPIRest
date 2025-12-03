package com.TalentoTechBackEndJavaSpringBoot.proyecto.dto;

import com.TalentoTechBackEndJavaSpringBoot.proyecto.model.Item;
import lombok.Data;
import java.util.ArrayList;
import java.util.List;

@Data
public class Carrito {
    private List<ItemCarrito> items = new ArrayList<>();

    // Agregar item: si ya existe, suma cantidad; si no, lo agrega
    public void agregarItem(Item item, Integer cantidad) {
        for (ItemCarrito i : items) {
            if (i.getItem().getId().equals(item.getId())) {
                i.setCantidad(i.getCantidad() + cantidad);
                return;
            }
        }
        items.add(new ItemCarrito(item, cantidad));
    }

    public Double getTotal() {
        return items.stream().mapToDouble(ItemCarrito::getSubtotal).sum();
    }

    public void vaciar() {
        items.clear();
    }

    public void removerItem(Long itemId) {
        items.removeIf(itemCarrito -> itemCarrito.getItem().getId().equals(itemId));
    }

}