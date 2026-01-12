package com.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.exception.ProductNotFoundException;
import com.model.Product;
import com.repository.ProductRepository;

@Service
public class ProductService {

	private final ProductRepository repo;

	public ProductService(ProductRepository repo) {
		this.repo = repo;
	}

	public Product save(Product product) {
		return repo.save(product);
	}

	public List<Product> getAll() {
		return repo.findAll();
	}

	// ---------- GET BY ID ----------

	// Create a method to fetch product by id

	// Call repository method to find product by id (returns Optional)

	// Check if product is present:
	//   - If present, return the product
	//   - If not present, throw ProductNotFoundException with message 
	//     "Product not found with id: "


	// ---------- UPDATE ----------

	// Create a method to update product using id and updated Product object

	// Call repository method to find product by id (returns Optional)

	// Check if product is present:
	//   - If present:
	//       - Get existing product
	//       - Update name and price using updated product
	//       - Save updated product using repository
	//       - Return updated product
	//   - If not present:
	//       - Throw ProductNotFoundException with message 
	//         "Product not found with id: "


	// ---------- DELETE ----------

	// Create a method to delete product using id

	// Call repository method to find product by id (returns Optional)

	// Check if product is present:
	//   - If present, delete the product using repository
	//   - If not present, throw ProductNotFoundException with message 
	//     "Product not found with id: "


}