package com.company.inventory.services;

import org.springframework.http.ResponseEntity;
import com.company.inventory.response.ProductResponseRest;
import com.company.inventory.model.Product;

public interface IProductService {
    public ResponseEntity<ProductResponseRest> save(Product product, Long categoryId);
    public ResponseEntity<ProductResponseRest> searchById(Long id);
    public ResponseEntity<ProductResponseRest> search();
    // Métodos a añadir:
    public ResponseEntity<ProductResponseRest> deleteById(Long id);
    public ResponseEntity<ProductResponseRest> update(Product product, Long categoryId, Long id);
}
