package com.InventorySystem.productManagement.Service;

import com.InventorySystem.productManagement.model.Product;
import com.InventorySystem.productManagement.Repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class  ProductServiceImpl implements ProductService {

    private final ProductRepository repo;

    public ProductServiceImpl(ProductRepository repo) {
        this.repo = repo;
    }
    @Override
    public Product createProduct(Product product) {
        return repo.save(product);
    }

    @Override
    public Product updateProduct(Integer id, Product product) {
        Product existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        existing.setCode(product.getCode());
        existing.setName(product.getName());
        existing.setCategory(product.getCategory());
        existing.setPrice(product.getPrice());
        existing.setQuantity(product.getQuantity());
        existing.setSupplier(product.getSupplier());
        return repo.save(existing);
    }
    @Override
    public Product getProductById(Integer id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
    }

    @Override
    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    @Override
    public void deleteProduct(Integer id) {
        repo.deleteById(id);
    }
}