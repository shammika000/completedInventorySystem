package com.InventorySystem.notification.Repository;

import com.InventorySystem.notification.model.LowStockAlert;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AlertRepository extends JpaRepository<LowStockAlert, Long> {

    boolean existsByProductNameAndAcknowledgedFalse(String productName);
}
