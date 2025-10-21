package com.InventorySystem.inventoryMonitoring.strategy;

public class ReorderPointStrategy implements ReorderStrategy {

    @Override
    public int calculateReorderQuantity(int currentStock, int averageDemand, int reorderPoint, int maxStock) {
        if (currentStock <= reorderPoint) {
            return Math.max(0, maxStock - currentStock); // refill to maximum stock
        }
        return 0; // no reorder needed
    }
}
