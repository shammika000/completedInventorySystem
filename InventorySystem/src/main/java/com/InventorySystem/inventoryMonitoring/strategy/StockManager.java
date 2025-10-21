package com.InventorySystem.inventoryMonitoring.strategy;

public class StockManager {

    private final String productName;
    private int currentStock;
    private int reorderPoint;
    private int maxStock;
    private int averageDemand;
    private ReorderStrategy reorderStrategy;

    public StockManager(String productName, int currentStock, int reorderPoint, int maxStock, int averageDemand) {
        this.productName = productName;
        this.currentStock = currentStock;
        this.reorderPoint = reorderPoint;
        this.maxStock = maxStock;
        this.averageDemand = averageDemand;
    }

    public void setReorderStrategy(ReorderStrategy reorderStrategy) {
        this.reorderStrategy = reorderStrategy;
    }

    public void checkAndReorder() {
        if (reorderStrategy == null) {
            System.out.println("❌ No reorder strategy set for " + productName);
            return;
        }

        int qty = reorderStrategy.calculateReorderQuantity(currentStock, averageDemand, reorderPoint, maxStock);

        if (qty > 0) {
            System.out.printf("🔄 Reorder triggered for %s → Quantity to order: %d%n", productName, qty);
            placeOrder(qty);
        } else {
            System.out.printf("✅ No reorder needed for %s (Current stock: %d)%n", productName, currentStock);
        }
    }

    private void placeOrder(int qty) {
        currentStock += qty; // simulate stock arrival
        System.out.printf("📦 Order placed for %s. Updated stock: %d%n", productName, currentStock);
    }

    // Getter for InventoryService to update DB
    public int getCurrentStock() {
        return currentStock;
    }
}
