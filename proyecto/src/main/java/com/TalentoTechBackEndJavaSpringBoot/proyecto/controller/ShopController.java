package com.TalentoTechBackEndJavaSpringBoot.proyecto.controller;

import com.TalentoTechBackEndJavaSpringBoot.proyecto.dto.Carrito;
import com.TalentoTechBackEndJavaSpringBoot.proyecto.model.Item;
import com.TalentoTechBackEndJavaSpringBoot.proyecto.repository.ItemRepository;
import com.TalentoTechBackEndJavaSpringBoot.proyecto.service.ShopService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@SessionAttributes("carrito")
public class ShopController {

    @Autowired
    private ItemRepository itemRepository;

    @Autowired
    private ShopService shopService;

    // Inicializa el carrito
    @ModelAttribute("carrito")
    public Carrito carrito() {
        return new Carrito();
    }


    @GetMapping("/")
    public String verHome() {
        return "index";
    }

    // 1. Mostrar vista de la tienda (Cliente)
    @GetMapping("/tienda")
    public String verTienda(Model model) {
        model.addAttribute("items", itemRepository.findAll());
        return "vista_tienda";
    }

    // 2. Agregar al carrito
    @PostMapping("/tienda/agregar/{id}")
    public String agregarItem(@PathVariable Long id,
                              @RequestParam(defaultValue = "1") Integer cantidad,
                              @ModelAttribute("carrito") Carrito carrito) {
        Item item = itemRepository.findById(id).orElse(null);

        if (item != null && item.getStock() >= cantidad) {
            carrito.agregarItem(item, cantidad);
        }
        return "redirect:/tienda"; // Recarga la página de la tienda
    }


    @PostMapping("/tienda/remover/{id}")
    public String removerItemDelCarrito(@PathVariable Long id,
                                        @ModelAttribute("carrito") Carrito carrito) {
        // Llama al método que debe estar en tu clase Carrito.java
        carrito.removerItem(id);
        return "redirect:/tienda";
    }


    // 3. Realizar compra
    @PostMapping("/tienda/comprar")
    public String comprar(@ModelAttribute("carrito") Carrito carrito, Model model) {
        try {
            Double totalCompra = carrito.getTotal();
            shopService.procesarCompra(carrito);

            model.addAttribute("total", totalCompra);
            return "resumen_compra"; // Vista de éxito
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("items", itemRepository.findAll());
            return "vista_tienda";
        }
    }
}