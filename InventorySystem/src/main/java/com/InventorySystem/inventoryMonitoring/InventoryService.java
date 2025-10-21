package com.InventorySystem.inventoryMonitoring;

import com.InventorySystem.inventoryMonitoring.strategy.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InventoryService {

	private final InventoryRepository repository;

	public InventoryService(InventoryRepository repository) {
		this.repository = repository;
	}

	// ---------- Existing CRUD ----------
	public List<inventory> findAll() {
		return repository.findAll();
	}

	public Optional<inventory> findById(Long id) {
		return repository.findById(id);
	}

	public inventory save(inventory item) {
		return repository.save(item);
	}

	public void deleteById(Long id) {
		repository.deleteById(id);
	}

	// ----------Replenishment Strategy ----------
	public void replenishInventory(Long id, String strategyType) {
		inventory item = repository.findById(id).orElseThrow(() -> new RuntimeException("Item not found"));

		// Create StockManager for this item
		StockManager manager = new StockManager(
				item.getName(),
				item.getQuantity(),
				item.getReorderPoint(),
				item.getMaxStock(),
				item.getAverageDemand()
		);

		// Select strategy
		switch (strategyType.toUpperCase()) {
			case "JIT":
				manager.setReorderStrategy(new JITReorder());
				break;
			case "EOQ":
				manager.setReorderStrategy(new EOQReorder(50, 10));
				break;
			case "REORDERPOINT":
			default:
				manager.setReorderStrategy(new ReorderPointStrategy());
		}

		// Execute reorder
		manager.checkAndReorder();

		// Update stock quantity in database
		item.setQuantity(manager.getCurrentStock());
		repository.save(item);
	}
}
