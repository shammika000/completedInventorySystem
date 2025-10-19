package com.InventorySystem.notification.Service;

import com.InventorySystem.notification.Repository.AlertRepository;
import com.InventorySystem.productManagement.Repository.ProductRepository;
import com.InventorySystem.notification.model.LowStockAlert;
import com.InventorySystem.productManagement.model.Product;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class NotificationsandAlertsServiceimpl implements NotificationsandAlertsService {

    private final ProductRepository productRepo;
    private final AlertRepository alertRepo;

    public NotificationsandAlertsServiceimpl(ProductRepository productRepo, AlertRepository alertRepo) {
        this.productRepo = productRepo;
        this.alertRepo = alertRepo;
    }

    // ------------------- NEW: Check and Create Alert for Single Product (By ID) -------------------
    @Override
    @Transactional
    public LowStockAlert checkAndCreateAlertForProduct(Integer productId) {
        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + productId));

        // 1. Low Stock Check (Fixed threshold: 20)
        if (product.getQuantity() >= 20) {
            throw new IllegalStateException("Product ID " + productId + " is NOT Low Stock (Qty: " + product.getQuantity() + " >= 20). No alert created.");
        }

        // 2. Duplicate Check: Must use the SIMPLE product name for consistency
        if (alertRepo.existsByProductNameAndAcknowledgedFalse(product.getName())) {
            throw new IllegalStateException("An unacknowledged alert already exists for " + product.getName() + ". No new alert created.");
        }

        // 3. Create the alert
        LowStockAlert alert = new LowStockAlert();
        // Set the simple name for consistency across all alert types and for duplicate check
        alert.setProductName(product.getName());
        alert.setCurrentQuantity(product.getQuantity());
        alert.setAcknowledged(false);

        return alertRepo.save(alert);
    }

    // ------------------- Existing: Automatic Stock Level Check -------------------
    @Override
    @Transactional
    public void checkStockLevels() {
        // Get all products and filter for low stock
        List<Product> allProducts = productRepo.findAll();
        List<Product> lowStockProducts = allProducts.stream()
                .filter(product -> product.getQuantity() < 20)
                .toList();
        
        System.out.println("Found " + lowStockProducts.size() + " low stock products.");

        for (Product product : lowStockProducts) {
            // Duplicate Check: Must use the SIMPLE product name (Crucial fix for repeat alerts)
            if (alertRepo.existsByProductNameAndAcknowledgedFalse(product.getName())) {
                System.out.println("Skipped duplicate alert for: " + product.getName());
                continue;
            }

            LowStockAlert alert = new LowStockAlert();
            // Set the simple name for consistency and duplicate check
            alert.setProductName(product.getName());
            alert.setCurrentQuantity(product.getQuantity());
            alert.setAcknowledged(false);

            alertRepo.save(alert);
            System.out.println("Saved alert for product: " + product.getName());
        }
    }

    // ------------------- Existing: Manual Alert Creation (POST /api/alerts/create) -------------------
    @Override
    public LowStockAlert createAlert(String productName, int currentQuantity) {

        // NEW FIX: Prevent manual alert creation if the stock is not low (Qty >= 20)
        if (currentQuantity >= 20) {
            throw new IllegalStateException("Cannot create alert: Quantity (" + currentQuantity + ") is not below the low stock threshold (20).");
        }

        // Existing: Check for duplicate alert
        if (alertRepo.existsByProductNameAndAcknowledgedFalse(productName)) {
            throw new IllegalStateException("An unacknowledged alert already exists for " + productName + ". Please acknowledge the existing alert first.");
        }

        // Set the simple name for consistency
        LowStockAlert alert = new LowStockAlert(productName, currentQuantity);

        return alertRepo.save(alert);
    }

    // ------------------- Other CRUD Methods -------------------

    @Override
    public List<LowStockAlert> getAllAlerts() {
        return alertRepo.findAll();
    }

    @Override
    public LowStockAlert acknowledgeAlert(Long alertId) {
        LowStockAlert alert = alertRepo.findById(alertId)
                .orElseThrow(() -> new RuntimeException("Alert not found with id: " + alertId));
        alert.setAcknowledged(true);
        return alertRepo.save(alert);
    }

    @Override
    public void deleteAlert(Long alertId) {
        if (!alertRepo.existsById(alertId)) {
            throw new RuntimeException("Alert not found with id: " + alertId);
        }
        alertRepo.deleteById(alertId);
    }
}