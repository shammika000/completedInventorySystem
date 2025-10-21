package com.InventorySystem.inventoryMonitoring;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/inventory")
public class InventoryController {

	private final InventoryService service;

	public InventoryController(InventoryService service) {
		this.service = service;
	}

	// ---------- Existing CRUD ----------
	@GetMapping
	public String list(Model model) {
		List<inventory> items = service.findAll();
		model.addAttribute("items", items);
		return "inventory/list";
	}

	@GetMapping("/create")
	public String createForm(Model model) {
		model.addAttribute("item", new inventory());
		return "inventory/form";
	}

	@PostMapping
	public String create(@ModelAttribute("item") inventory item, BindingResult result) {
		if (result.hasErrors()) {
			return "inventory/form";
		}
		service.save(item);
		return "redirect:/inventory";
	}

	@GetMapping("/edit/{id}")
	public String editForm(@PathVariable Long id, Model model) {
		Optional<inventory> item = service.findById(id);
		if (item.isEmpty()) {
			return "redirect:/inventory";
		}
		model.addAttribute("item", item.get());
		return "inventory/form";
	}

	@PostMapping("/update/{id}")
	public String update(@PathVariable Long id, @ModelAttribute("item") inventory updated, BindingResult result) {
		if (result.hasErrors()) {
			return "inventory/form";
		}
		updated.setId(id);
		service.save(updated);
		return "redirect:/inventory";
	}

	@GetMapping("/delete/{id}")
	public String delete(@PathVariable Long id) {
		service.deleteById(id);
		return "redirect:/inventory";
	}

	@GetMapping("/{id}")
	public String details(@PathVariable Long id, Model model) {
		Optional<inventory> item = service.findById(id);
		if (item.isEmpty()) {
			return "redirect:/inventory";
		}
		model.addAttribute("item", item.get());
		return "inventory/details";
	}

	// ---------- NEW: Replenishment ----------
	@GetMapping("/replenish/{id}")
	public String replenish(@PathVariable Long id, @RequestParam String strategy) {
		service.replenishInventory(id, strategy);
		return "redirect:/inventory";
	}
}
