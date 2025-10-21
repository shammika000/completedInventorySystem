package com.InventorySystem.inventoryMonitoring;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "inventory_items")
public class inventory {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String sku;
	private String name;
	private String description;

	private Integer quantity;
	private Double unitPrice;

	// ---------- New fields for Replenishment Strategy ----------
	private Integer reorderPoint;
	private Integer maxStock;
	private Integer averageDemand;

	// ---------- Getters & Setters ----------
	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }

	public String getSku() { return sku; }
	public void setSku(String sku) { this.sku = sku; }

	public String getName() { return name; }
	public void setName(String name) { this.name = name; }

	public String getDescription() { return description; }
	public void setDescription(String description) { this.description = description; }

	public Integer getQuantity() { return quantity; }
	public void setQuantity(Integer quantity) { this.quantity = quantity; }

	public Double getUnitPrice() { return unitPrice; }
	public void setUnitPrice(Double unitPrice) { this.unitPrice = unitPrice; }

	// ---------- New Getters & Setters ----------
	public Integer getReorderPoint() { return reorderPoint; }
	public void setReorderPoint(Integer reorderPoint) { this.reorderPoint = reorderPoint; }

	public Integer getMaxStock() { return maxStock; }
	public void setMaxStock(Integer maxStock) { this.maxStock = maxStock; }

	public Integer getAverageDemand() { return averageDemand; }
	public void setAverageDemand(Integer averageDemand) { this.averageDemand = averageDemand; }
}
