package com.InventorySystem.returnAndRefundManagement.Service;

import com.InventorySystem.returnAndRefundManagement.model.returnAndRefund;
import java.util.List;

public interface ReturnAndRefundService {

    // ---------- CRUD ----------
    returnAndRefund create(returnAndRefund request);
    returnAndRefund update(Long id, returnAndRefund request);
    void delete(Long id);
    returnAndRefund getById(Long id);
    List<returnAndRefund> getAll();

    // ---------- Use Cases ----------
    returnAndRefund processReturn(returnAndRefund request);
    returnAndRefund getByTransactionId(String transactionId);
    returnAndRefund approveReturn(Long id);

    returnAndRefund rejectReturn(Long id, String reason);
}

