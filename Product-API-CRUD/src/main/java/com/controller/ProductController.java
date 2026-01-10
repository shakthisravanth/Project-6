package com.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.model.Product;
import com.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {

	private final ProductService service;

	public ProductController(ProductService service) {
		this.service = service;
	}

	@PostMapping
	public Product addProduct(@RequestBody Product product) {
		return service.save(product);
	}

	@GetMapping
	public List<Product> getAllProducts() {
		return service.getAll();
	}

	@GetMapping("/{id}")
	public Product getProduct(@PathVariable int id) {
		return service.getById(id);
	}

	@PutMapping("/{id}")
	public Product updateProduct(@PathVariable int id, @RequestBody Product product) {
		return service.update(id, product);
	}

	@DeleteMapping("/{id}")
	public String deleteProduct(@PathVariable int id) {
		service.delete(id);
		return "Product deleted with id: " + id;
	}
}