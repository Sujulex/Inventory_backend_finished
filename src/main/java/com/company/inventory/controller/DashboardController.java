package com.company.inventory.controller;

import com.company.inventory.dao.ICategoryDao;
import com.company.inventory.dao.IProductDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/dashboard")
public class DashboardController {

    @Autowired
    private IProductDao productDao;

    @Autowired
    private ICategoryDao categoryDao;

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();

        // 1. Contar total de productos
        long totalProducts = productDao.count();

        // 2. Contar total de categorías
        long totalCategories = categoryDao.count();

        // 3. Contar productos con stock bajo directamente en la base de datos
        // Pasamos un 5 para contar los que tengan 5 o menos unidades
        long lowStock = productDao.countByAccountLessThanEqual(5);

        stats.put("totalProducts", totalProducts);
        stats.put("totalCategories", totalCategories);
        stats.put("lowStock", lowStock);

        return ResponseEntity.ok(stats);
    }
}
