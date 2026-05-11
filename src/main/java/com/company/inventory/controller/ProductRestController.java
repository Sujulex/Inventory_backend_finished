package com.company.inventory.controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.company.inventory.model.Product;
import com.company.inventory.response.ProductResponseRest;
import com.company.inventory.services.IProductService;

@CrossOrigin(origins = {"http://localhost:4200"})
@RestController
@RequestMapping("/api/v1")
public class ProductRestController {

	@Autowired
	private IProductService productService;

	/**
	 * Guardar productos
	 * @param picture
	 * @param name
	 * @param price
	 * @param account
	 * @param categoryId
	 * @return
	 * @throws IOException
	 */
	@PostMapping("/products")
	public ResponseEntity<ProductResponseRest> save(
			@RequestParam("picture") MultipartFile picture,
			@RequestParam("name") String name,
			@RequestParam("price") int price,
			@RequestParam("account") int account,
			@RequestParam("categoryId") Long categoryId) throws IOException {

		Product product = new Product();
		product.setName(name);
		product.setPrice(price);
		product.setAccount(account);
		product.setPicture(picture.getBytes()); // Convertimos la imagen a bytes para el BLOB

		return productService.save(product, categoryId);
	}

	/**
	 * Buscar producto por ID
	 * @param id
	 * @return
	 */
	@GetMapping("/products/{id}")
	public ResponseEntity<ProductResponseRest> searchById(@PathVariable Long id) {
		return productService.searchById(id);
	}

	/**
	 * Listar todos los productos
	 * @return
	 */
	@GetMapping("/products")
	public ResponseEntity<ProductResponseRest> search() {
		return productService.search();
	}

	/**
	 * Eliminar producto
	 * @param id
	 * @return
	 */
	@DeleteMapping("/products/{id}")
	public ResponseEntity<ProductResponseRest> deleteById(@PathVariable Long id) {
		// Nota: Asegúrate de tener implementado deleteById en tu Service
		return productService.deleteById(id);
	}

	/**
	 * Actualizar producto
	 * @param picture
	 * @param name
	 * @param price
	 * @param account
	 * @param categoryId
	 * @param id
	 * @return
	 * @throws IOException
	 */
	@PutMapping("/products/{id}")
	public ResponseEntity<ProductResponseRest> update(
	        @RequestParam(value = "picture", required = false) MultipartFile picture, // <-- Opcional
	        @RequestParam("name") String name,
	        @RequestParam("price") int price,
	        @RequestParam("account") int account,
	        @RequestParam("categoryId") Long categoryId,
	        @PathVariable Long id) throws IOException {

	    Product product = new Product();
	    product.setName(name);
	    product.setPrice(price);
	    product.setAccount(account);
	    
	    // Solo asignamos bytes si el usuario realmente subió un archivo
	    if (picture != null && !picture.isEmpty()) {
	        product.setPicture(picture.getBytes());
	    }

	    return productService.update(product, categoryId, id);
	}

}
