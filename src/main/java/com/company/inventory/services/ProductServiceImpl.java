package com.company.inventory.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.company.inventory.dao.ICategoryDao;
import com.company.inventory.dao.IProductDao;
import com.company.inventory.model.Category;
import com.company.inventory.model.Product;
import com.company.inventory.response.ProductResponseRest;

@Service
public class ProductServiceImpl implements IProductService {

	@Autowired
	private ICategoryDao categoryDao;

	@Autowired
	private IProductDao productDao;

	@Override
	@Transactional
	public ResponseEntity<ProductResponseRest> save(Product product, Long categoryId) {
		ProductResponseRest response = new ProductResponseRest();
		List<Product> list = new ArrayList<>();

		try {
			// 1. Buscar la categoría para asociarla
			Optional<Category> category = categoryDao.findById(categoryId);

			if (category.isPresent()) {
				product.setCategory(category.get());
			} else {
				response.setMetadata("Respuesta nok", "-1", "Categoría no encontrada");
				return new ResponseEntity<ProductResponseRest>(response, HttpStatus.NOT_FOUND);
			}

			// 2. Guardar el producto
			Product productSaved = productDao.save(product);

			if (productSaved != null) {
				list.add(productSaved);
				response.getProductResponse().setProducts(list);
				response.setMetadata("Respuesta ok", "00", "Producto guardado");
			} else {
				response.setMetadata("Respuesta nok", "-1", "Producto no guardado");
				return new ResponseEntity<ProductResponseRest>(response, HttpStatus.BAD_REQUEST);
			}

		} catch (Exception e) {
			response.setMetadata("Respuesta nok", "-1", "Error al guardar producto");
			return new ResponseEntity<ProductResponseRest>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}

		return new ResponseEntity<ProductResponseRest>(response, HttpStatus.OK);
	}

	@Override
	@Transactional(readOnly = true)
	public ResponseEntity<ProductResponseRest> search() {
		ProductResponseRest response = new ProductResponseRest();
		try {
			List<Product> products = (List<Product>) productDao.findAll();
			response.getProductResponse().setProducts(products);
			response.setMetadata("Respuesta ok", "00", "Respuesta exitosa");
		} catch (Exception e) {
			response.setMetadata("Respuesta nok", "-1", "Error al buscar productos");
			return new ResponseEntity<ProductResponseRest>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return new ResponseEntity<ProductResponseRest>(response, HttpStatus.OK);
	}

	@Override
	@Transactional(readOnly = true)
	public ResponseEntity<ProductResponseRest> searchById(Long id) {
		ProductResponseRest response = new ProductResponseRest();
		List<Product> list = new ArrayList<>();
		try {
			Optional<Product> product = productDao.findById(id);
			if (product.isPresent()) {
				list.add(product.get());
				response.getProductResponse().setProducts(list);
				response.setMetadata("Respuesta ok", "00", "Producto encontrado");
			} else {
				response.setMetadata("Respuesta nok", "-1", "Producto no encontrado");
				return new ResponseEntity<ProductResponseRest>(response, HttpStatus.NOT_FOUND);
			}
		} catch (Exception e) {
			response.setMetadata("Respuesta nok", "-1", "Error al buscar por id");
			return new ResponseEntity<ProductResponseRest>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return new ResponseEntity<ProductResponseRest>(response, HttpStatus.OK);
	}
	
	@Override
	@Transactional
	public ResponseEntity<ProductResponseRest> deleteById(Long id) {
	    ProductResponseRest response = new ProductResponseRest();
	    try {
	        // Buscamos si existe antes de borrar
	        Optional<Product> product = productDao.findById(id);
	        
	        if (product.isPresent()) {
	            productDao.deleteById(id);
	            response.setMetadata("Respuesta ok", "00", "Producto eliminado");
	        } else {
	            response.setMetadata("Respuesta nok", "-1", "Producto no encontrado");
	            return new ResponseEntity<ProductResponseRest>(response, HttpStatus.NOT_FOUND);
	        }
	    } catch (Exception e) {
	        response.setMetadata("Respuesta nok", "-1", "Error al eliminar producto");
	        return new ResponseEntity<ProductResponseRest>(response, HttpStatus.INTERNAL_SERVER_ERROR);
	    }
	    return new ResponseEntity<ProductResponseRest>(response, HttpStatus.OK);
	}

	@Override
	@Transactional
	public ResponseEntity<ProductResponseRest> update(Product product, Long categoryId, Long id) {
	    ProductResponseRest response = new ProductResponseRest();
	    List<Product> list = new ArrayList<>();

	    try {
	        // 1. Validar si la categoría existe
	        Optional<Category> category = categoryDao.findById(categoryId);
	        if (category.isPresent()) {
	            product.setCategory(category.get());
	        } else {
	            response.setMetadata("Respuesta nok", "-1", "Categoría no encontrada");
	            return new ResponseEntity<ProductResponseRest>(response, HttpStatus.NOT_FOUND);
	        }

	        // 2. Validar si el producto existe
	        Optional<Product> productSearch = productDao.findById(id);
	        if (productSearch.isPresent()) {
	            productSearch.get().setName(product.getName());
	            productSearch.get().setPrice(product.getPrice());
	            productSearch.get().setAccount(product.getAccount());
	            productSearch.get().setCategory(product.getCategory());

	            // IMPORTANTE: Solo actualizar la foto si se envió una nueva
	            if (product.getPicture() != null) {
	                productSearch.get().setPicture(product.getPicture());
	            }

	            productDao.save(productSearch.get());
	            
	        } else {
	            response.setMetadata("Respuesta nok", "-1", "Producto no encontrado");
	            return new ResponseEntity<ProductResponseRest>(response, HttpStatus.NOT_FOUND);
	        }

	    } catch (Exception e) {
	        response.setMetadata("Respuesta nok", "-1", "Error al actualizar producto");
	        return new ResponseEntity<ProductResponseRest>(response, HttpStatus.INTERNAL_SERVER_ERROR);
	    }
	    return new ResponseEntity<ProductResponseRest>(response, HttpStatus.OK);
	}
}
