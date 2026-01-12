package com.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.dto.ProductRequestDTO;
import com.dto.ProductResponseDTO;
import com.model.Product;
import com.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {

	// Declare a private final variable for ProductService

	// Create a constructor to inject ProductService using constructor injection


	// ---------- CREATE ----------

	// Map this method to handle POST requests

	// Accept ProductRequestDTO from request body

	// Apply validation using @Valid

	// Create a Product object

	// Set name and price from DTO into Product

	// Call service method to save the product

	// Create ProductResponseDTO object

	// Set id, name, price from saved Product into response DTO

	// Return ProductResponseDTO


	// ---------- READ ALL ----------

	// Map this method to handle GET requests

	// Call service method to fetch all products

	// Create an empty list of ProductResponseDTO

	// Use a for-each loop to iterate through Product list

	// For each Product:
	//   - Create ProductResponseDTO
	//   - Set id, name, price
	//   - Add DTO to response list

	// Return the list of ProductResponseDTO


	// ---------- READ BY ID ----------

	// Map this method to handle GET request with path variable id

	// Accept id using @PathVariable

	// Call service method to fetch product by id

	// Convert Product to ProductResponseDTO

	// Return ProductResponseDTO


	// ---------- UPDATE ----------

	// Map this method to handle PUT request with path variable id

	// Accept id using @PathVariable

	// Accept ProductRequestDTO from request body with validation

	// Create Product object

	// Set updated values from DTO

	// Call service method to update product

	// Convert updated Product to ProductResponseDTO

	// Return ProductResponseDTO


	// ---------- DELETE ----------

	// Map this method to handle DELETE request with path variable id

	// Call service method to delete product

	// Return a success message with deleted product id

}