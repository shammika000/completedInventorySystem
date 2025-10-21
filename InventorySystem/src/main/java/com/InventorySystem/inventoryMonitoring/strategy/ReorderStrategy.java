package com.InventorySystem.inventoryMonitoring.strategy;

public interface ReorderStrategy {
    /**
     * Calculate reorder quantity based on current stock and other parameters
     */
    int calculateReorderQuantity(int currentStock, int averageDemand, int reorderPoint, int maxStock);
}
