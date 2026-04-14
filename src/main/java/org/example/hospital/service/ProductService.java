package org.example.hospital.service;

import org.example.hospital.entities.Product;

import java.util.List;

public interface ProductService {
    Product save(Product product);
    List<Product> findAll();
    Product findById(Long id);
    List<Product> search(String keyword);
    Product update(Product product);
    void delete(Long id);
}
