package com.stockpilot.service;

import com.stockpilot.model.Product;
import com.stockpilot.repository.ProductRepository;

import java.util.List;
import java.util.Optional;

public class ProductService {

    private final ProductRepository repository = new ProductRepository();

    public void addProduct(Product product) {
        repository.save(product);
    }

    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    public Optional<Product> getProductById(int id) {
        return repository.findById(id);
    }

    public void updateProduct(Product product) {
        repository.update(product);
    }

    public boolean deleteProduct(int id) {
        return repository.deleteById(id);
    }
}