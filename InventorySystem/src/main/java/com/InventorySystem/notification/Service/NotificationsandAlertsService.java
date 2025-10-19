package com.InventorySystem.notification.Service;

import com.InventorySystem.notification.model.LowStockAlert;
import java.util.List;

public interface NotificationsandAlertsService {

    LowStockAlert createAlert(String productName, int currentQuantity);

    // NEW: Check and create alert for a single product by ID
    
    LowStockAlert checkAndCreateAlertForProduct(Integer productId);

    // Check stock levels and create alerts (Existing 'Automatic' check)
    void checkStockLevels();

    // Get all low stock alerts
    List<LowStockAlert> getAllAlerts();

    // Acknowledge a specific alert (update)
    LowStockAlert acknowledgeAlert(Long alertId);

    void deleteAlert(Long alertId);
}