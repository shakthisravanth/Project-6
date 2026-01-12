package com.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.dto.ProductRequestDTO;
import com.model.Product;
import com.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {

	private final ProductService service;

	public ProductController(ProductService service) {
		this.service = service;
	}

	// Create a POST mapping method to handle adding a new product

	// The method should return a Product object

	// Accept ProductRequestDTO from request body and apply validation using @Valid

	// Inside the method, create a new Product object

	// Set the product name using the value from dto

	// Set the product price using the value from dto

	// Call the service layer save method and return the saved product


	@GetMapping
	public List<Product> getAllProducts() {
		return service.getAll();
	}
}
