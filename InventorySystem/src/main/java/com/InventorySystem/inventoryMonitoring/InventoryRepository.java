package com.InventorySystem.inventoryMonitoring;

import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryRepository extends JpaRepository<inventory, Long> {
}


