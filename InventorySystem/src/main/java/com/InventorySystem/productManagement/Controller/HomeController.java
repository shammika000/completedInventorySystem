package com.InventorySystem.productManagement.Controller;

import com.InventorySystem.productManagement.Service.ProductService;
import com.InventorySystem.productManagement.model.Product;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/products")
public class HomeController {

    private final ProductService service;

    public HomeController(ProductService service) {
        this.service = service;
    }

    // 1. Dashboard
    @GetMapping
    public String home(Model model) {
        model.addAttribute("products", service.getAllProducts());
        model.addAttribute("product", new Product());
        return "indexProduct"; // Renders the indexProduct.html
    }

    @GetMapping("/add")
    public String showAddProductForm(Model model) {
        model.addAttribute("product", new Product());
        return "addProduct"; // Renders the addProduct.html
    }

    @PostMapping("/add")
    public String addProduct(@ModelAttribute Product product) {
        service.createProduct(product);
        return "redirect:/products";
    }

    @GetMapping("/edit/{id}")
    public String editProduct(@PathVariable Integer id, Model model) {
        model.addAttribute("product", service.getProductById(id));
        return "addProduct";
    }

    // 5. Product Update
    @PostMapping("/update/{id}")
    public String updateProduct(@PathVariable Integer id, @ModelAttribute Product product) {
        service.updateProduct(id, product);
        return "redirect:/products";
    }

    // 6. Product Delete
    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable Integer id) {
        service.deleteProduct(id);
        return "redirect:/products";
    }
}