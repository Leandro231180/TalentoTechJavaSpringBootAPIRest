package com.TalentoTechBackEndJavaSpringBoot.proyecto.repository;

import com.TalentoTechBackEndJavaSpringBoot.proyecto.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {


    List<Item> findByNombreContainingIgnoreCase(String query);

}