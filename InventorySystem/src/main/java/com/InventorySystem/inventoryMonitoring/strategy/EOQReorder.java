package com.InventorySystem.inventoryMonitoring.strategy;

public class EOQReorder implements ReorderStrategy {

    private final double setupCost;
    private final double holdingCost;

    public EOQReorder(double setupCost, double holdingCost) {
        this.setupCost = setupCost;
        this.holdingCost = holdingCost;
    }

    @Override
    public int calculateReorderQuantity(int currentStock, int averageDemand, int reorderPoint, int maxStock) {
        if (averageDemand <= 0) return 0;

        // EOQ formula: sqrt(2 * D * S / H)
        int eoq = (int) Math.round(Math.sqrt((2.0 * averageDemand * setupCost) / holdingCost));

        // Ensure we don't exceed max stock
        return Math.min(eoq, Math.max(0, maxStock - currentStock));
    }
}
