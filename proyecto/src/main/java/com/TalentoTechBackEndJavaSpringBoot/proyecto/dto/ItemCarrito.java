package com.TalentoTechBackEndJavaSpringBoot.proyecto.dto;


import com.TalentoTechBackEndJavaSpringBoot.proyecto.model.Item;
import lombok.Data;
import lombok.AllArgsConstructor;

@Data
@AllArgsConstructor
public class ItemCarrito {
    private Item item;
    private Integer cantidad;

    public Double getSubtotal() {
        return item.getPrecio() * cantidad;
    }
}