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

	@PostMapping("/add")
	public Product addProduct(@RequestBody Product product) {
		return service.save(product);
	}

	@GetMapping("/all")
	public List<Product> getAllProducts() {
		return service.getAll();
	}
}