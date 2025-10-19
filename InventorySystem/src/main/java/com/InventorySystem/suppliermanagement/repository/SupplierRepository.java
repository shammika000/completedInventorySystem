package com.InventorySystem.suppliermanagement.repository;

import com.InventorySystem.suppliermanagement.model.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SupplierRepository extends JpaRepository<Supplier, Long>{
    List<Supplier> findByIsActiveTrue();
    Optional<Supplier> findBySupplierIdAndIsActiveTrue(Long id);
    List<Supplier> findByCategory(String category);
    boolean existsByName(String name);
}
