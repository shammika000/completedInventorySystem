package com.InventorySystem.inventoryMonitoring;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
public class InventoryService {

	private final InventoryRepository repository;

	public InventoryService(InventoryRepository repository) {
		this.repository = repository;
	}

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
}


