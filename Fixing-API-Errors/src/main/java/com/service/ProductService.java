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

	// Create a method that accepts product id and returns Product

	// Call repository method to find product by id (it should return Optional)

	// Check whether the Optional contains a value
	//   - If present, return the product
	//   - If not present, throw ProductNotFoundException with the message:
	//     "Product not found with id: "



	// ---------- UPDATE ----------

	// Create a method that accepts id and updated Product object and returns Product

	// Call repository method to find product by id (it should return Optional)

	// Check whether the product exists
	//   - If present:
	//       - Fetch the existing product
	//       - Update name using updated product
	//       - Update price using updated product
	//       - Save the updated product using repository
	//       - Return the saved product
	//   - If not present:
	//       - Throw ProductNotFoundException with the message:
	//         "Product not found with id: "



	// ---------- DELETE ----------

	// Create a method that accepts id and returns void

	// Call repository method to find product by id (it should return Optional)

	// Check whether the product exists
	//   - If present, delete the product using repository
	//   - If not present, throw ProductNotFoundException with the message:
	//     "Product not found with id: "

}
