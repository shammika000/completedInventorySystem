package com.InventorySystem.suppliermanagement.controller;


import com.InventorySystem.suppliermanagement.model.Supplier;
import com.InventorySystem.suppliermanagement.service.SupplierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/suppliers")
public class SupplierController {

    @Autowired
    private SupplierService supplierService;

    // Display all suppliers
    @GetMapping
    public String getAllSuppliers(Model model) {
        List<Supplier> suppliers = supplierService.getAllActiveSuppliers();
        model.addAttribute("suppliers", suppliers);
        return "supplier-list";
    }

    // Show add supplier form
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("supplier", new Supplier());
        model.addAttribute("categories", new String[]{"Local", "International"});
        return "supplier-form";
    }

    // Process add supplier form
    @PostMapping("/add")
    public String addSupplier(@ModelAttribute Supplier supplier,
                              Model model,
                              RedirectAttributes redirectAttributes) {
        try {
            supplierService.addSupplier(supplier);
            redirectAttributes.addFlashAttribute("message", "Supplier added successfully!");
            return "redirect:/suppliers";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("categories", new String[]{"Local", "International"});
            return "supplier-form";
        }
    }

    // Show edit supplier form
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Optional<Supplier> supplier = supplierService.getSupplierById(id);
        if (supplier.isPresent()) {
            model.addAttribute("supplier", supplier.get());
            model.addAttribute("categories", new String[]{"Local", "International"});
            return "supplier-form";
        } else {
            redirectAttributes.addFlashAttribute("error", "Supplier not found with id: " + id);
            return "redirect:/suppliers";
        }
    }

    // Process edit supplier form
    @PostMapping("/edit/{id}")
    public String updateSupplier(@PathVariable Long id,
                                 @ModelAttribute Supplier supplier,
                                 Model model,
                                 RedirectAttributes redirectAttributes) {
        try {
            supplierService.updateSupplier(id, supplier);
            redirectAttributes.addFlashAttribute("message", "Supplier updated successfully!");
            return "redirect:/suppliers";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("categories", new String[]{"Local", "International"});
            return "supplier-form";
        }
    }

    // Delete supplier
    @GetMapping("/delete/{id}")
    public String deleteSupplier(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        boolean deleted = supplierService.deleteSupplier(id);
        if (deleted) {
            redirectAttributes.addFlashAttribute("message", "Supplier deleted successfully!");
        } else {
            redirectAttributes.addFlashAttribute("error", "Supplier not found with id: " + id);
        }
        return "redirect:/suppliers";
    }

    // View supplier details
    @GetMapping("/view/{id}")
    public String viewSupplier(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Optional<Supplier> supplier = supplierService.getSupplierById(id);
        if (supplier.isPresent()) {
            model.addAttribute("supplier", supplier.get());
            return "supplier-details";
        } else {
            redirectAttributes.addFlashAttribute("error", "Supplier not found with id: " + id);
            return "redirect:/suppliers";
        }
    }
}