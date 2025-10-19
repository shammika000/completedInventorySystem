package com.InventorySystem.productManagement.Repository;

import com.InventorySystem.productManagement.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    Optional<Product> findByCode(String code);

}