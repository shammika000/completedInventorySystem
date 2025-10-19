package com.InventorySystem.productManagement.Service;

import com.InventorySystem.productManagement.model.Product;
import java.util.List;

public interface ProductService {
    Product createProduct(Product product);
    Product updateProduct(Integer id, Product product);
    Product getProductById(Integer id);
    List<Product> getAllProducts();
    void deleteProduct(Integer id);
}