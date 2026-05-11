package com.company.inventory.dao;

import org.springframework.data.repository.CrudRepository;
import com.company.inventory.model.Product;

public interface IProductDao extends CrudRepository<Product, Long> {
    
    // Usamos "Account" para que coincida exactamente con tu variable en Product.java
    long countByAccountLessThanEqual(int account); 
    
}
