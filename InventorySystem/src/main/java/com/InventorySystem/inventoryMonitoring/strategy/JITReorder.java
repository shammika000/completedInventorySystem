package com.InventorySystem.inventoryMonitoring.strategy;

public class JITReorder implements ReorderStrategy {

    @Override
    public int calculateReorderQuantity(int currentStock, int averageDemand, int reorderPoint, int maxStock) {
        if (currentStock < averageDemand) {
            return averageDemand - currentStock; // order just enough to meet demand
        }
        return 0; // no reorder needed
    }
}
