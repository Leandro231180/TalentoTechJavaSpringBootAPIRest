package com.TalentoTechBackEndJavaSpringBoot.proyecto.service;



import com.TalentoTechBackEndJavaSpringBoot.proyecto.dto.Carrito;
import com.TalentoTechBackEndJavaSpringBoot.proyecto.model.Item;
import com.TalentoTechBackEndJavaSpringBoot.proyecto.dto.ItemCarrito;
import com.TalentoTechBackEndJavaSpringBoot.proyecto.repository.ItemRepository; // Asumo que tienes esto
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ShopService {

    @Autowired
    private ItemRepository itemRepository;

    @Transactional
    public void procesarCompra(Carrito carrito) {
        for (ItemCarrito itemC : carrito.getItems()) {
            // Buscamos el producto fresco de la BD para ver el stock real
            Item itemDB = itemRepository.findById(itemC.getItem().getId())
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

            if (itemDB.getStock() < itemC.getCantidad()) {
                throw new RuntimeException("Stock insuficiente para: " + itemDB.getNombre());
            }

            // Restamos stock
            itemDB.setStock(itemDB.getStock() - itemC.getCantidad());
            itemRepository.save(itemDB);
        }
        // Limpiamos el carrito después de comprar
        carrito.vaciar();
    }
}
