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

	private final ProductService service;

	public ProductController(ProductService service) {
		this.service = service;
	}

	// Create a POST mapping method to add a new product

	// The method should return ProductResponseDTO

	// Accept ProductRequestDTO from request body and apply validation using @Valid

	// Inside the method, create a new Product object

	// Set product name using data from dto

	// Set product price using data from dto

	// Call the service layer to save the product and store the returned object

	// Create a new ProductResponseDTO object

	// Set the id from saved product into response DTO

	// Set the name from saved product into response DTO

	// Set the price from saved product into response DTO

	// Return the response DTO





	// Create a GET mapping method to fetch all products

	// The method should return a list of ProductResponseDTO

	// Call the service layer method to get the list of Product entities

	// Create an empty list to store ProductResponseDTO objects

	// Loop through each Product in the product list

		// Inside the loop, create a new ProductResponseDTO object

		// Set the id from Product into the DTO

		// Set the name from Product into the DTO

		// Set the price from Product into the DTO

		// Add the DTO object to the response list

	// After the loop, return the response list






	// Create a GET mapping method to fetch a product using its id

	// Use @PathVariable to read the id from the URL

	// The method should return ProductResponseDTO

	// Call the service layer method to get the product by id

	// If the returned product is null, temporarily return null
	// (Mention that proper exception handling will be implemented in a later lab)

	// If product is not null, create a new ProductResponseDTO object

	// Set the id from Product into the DTO

	// Set the name from Product into the DTO

	// Set the price from Product into the DTO

	// Return the DTO object





	// Create a PUT mapping method to update an existing product using id

	// Use @PathVariable to capture the id from the URL

	// Accept ProductRequestDTO from request body and apply validation using @Valid

	// Inside the method, create a new Product object

	// Set updated name from dto into product

	// Set updated price from dto into product

	// Call the service layer update method by passing id and product

	// If the returned product is null, return null for now
	// (Explain that proper exception handling will be added in later labs)

	// If update is successful, create a new ProductResponseDTO object

	// Set id from updated product into response DTO

	// Set name from updated product into response DTO

	// Set price from updated product into response DTO

	// Return the response DTO




	@DeleteMapping("/{id}")
	public String deleteProduct(@PathVariable int id) {
		service.delete(id);
		return "Product deleted with id: " + id;
	}
	
}