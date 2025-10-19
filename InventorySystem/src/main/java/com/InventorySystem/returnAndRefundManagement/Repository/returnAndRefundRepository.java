package com.InventorySystem.returnAndRefundManagement.Repository;

import com.InventorySystem.returnAndRefundManagement.model.returnAndRefund;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface returnAndRefundRepository extends JpaRepository<returnAndRefund, Long> {
    Optional<returnAndRefund> findByTransactionId(String transactionId);
}
