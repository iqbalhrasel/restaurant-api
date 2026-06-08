package com.pxc.restaurant_api.products;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    @EntityGraph(attributePaths = "category")
    @Query("SELECT p FROM Product p")
    List<Product> getAll();

    @EntityGraph(attributePaths = "category")
    @Query("SELECT p FROM Product p WHERE p.enabled=:enabled")
    List<Product> getAllByEnabled(@Param(value = "enabled") boolean enabled);
}
