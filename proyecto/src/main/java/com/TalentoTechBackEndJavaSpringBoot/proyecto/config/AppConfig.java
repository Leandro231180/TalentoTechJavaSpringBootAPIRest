package com.TalentoTechBackEndJavaSpringBoot.proyecto.config;

import com.TalentoTechBackEndJavaSpringBoot.proyecto.service.ShoppingCart;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.context.annotation.SessionScope;

@Configuration
public class AppConfig {

    @Bean
    @SessionScope
    public ShoppingCart shoppingCart() {
        return new ShoppingCart();
    }
}