
package com.TalentoTechBackEndJavaSpringBoot.proyecto.config;

import com.TalentoTechBackEndJavaSpringBoot.proyecto.model.Item;
import com.TalentoTechBackEndJavaSpringBoot.proyecto.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private ItemRepository itemRepository;

    @Override
    public void run(String... args) throws Exception {
        itemRepository.deleteAll();

        Item item1 = new Item();
        item1.setNombre("Laptop Pro");
        item1.setDescripcion("Una laptop potente para profesionales.");
        item1.setPrecio(1200.50);
        item1.setStock(10);
        item1.setImageUrl("https://planetagames.com.ar/wp-content/uploads/2021/10/LEGION-5-82JW0012US-FRONT-0-WEB.jpg");
        itemRepository.save(item1);

        Item item2 = new Item();
        item2.setNombre("Mouse Inalámbrico");
        item2.setDescripcion("Mouse ergonómico con conexión Bluetooth.");
        item2.setPrecio(25.99);
        item2.setStock(50);
        item2.setImageUrl("https://www.soscomputacion.com.ar/20971-thickbox_default/mouse-inalambrico-gamer-logitech-g502-lightspeed-g-series-16000dpi-rgb.jpg");
        itemRepository.save(item2);

        Item item3 = new Item();
        item3.setNombre("Teclado Mecánico");
        item3.setDescripcion("Teclado con switches Cherry MX Blue.");
        item3.setPrecio(89.90);
        item3.setStock(25);
        item3.setImageUrl("https://spacegamer.com.ar/img/Public/1058-producto-1019-producto-teclado-kumara-k552-rainbow-switch-red-7-7478-7982.jpg");
        itemRepository.save(item3);

        Item item4 = new Item();
        item4.setNombre("Monitor 4K");
        item4.setDescripcion("Monitor de 27 pulgadas con resolución 4K.");
        item4.setPrecio(450.00);
        item4.setStock(0);
        item4.setImageUrl("https://images.samsung.com/is/image/samsung/ar-lu32j590-lu32j590uqlxzb-frontblack-100904860?$624_624_PNG$");
        itemRepository.save(item4);


        Item item5 = new Item();
        item5.setNombre("intel core i7-14700k");
        item5.setDescripcion("Procesador Intel core i7-14700k");
        item5.setPrecio(450.00);
        item5.setStock(10);
        item5.setImageUrl("https://acf.geeknetic.es/imgw/imagenes/auto/2023/10/12/q9f-i7-14700k-w00w.png?f=webp");
        itemRepository.save(item5);
        System.out.println(">>> ¡Base de datos inicializada con 5 productos de prueba!");
    }
}