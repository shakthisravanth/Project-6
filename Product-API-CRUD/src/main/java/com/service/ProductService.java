package com.service;

import java.util.List;

import org.springframework.stereotype.Service;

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

	public Product getById(int id) {
		return repo.findById(id).orElse(null);
	}

	public Product update(int id, Product updatedProduct) {
		Product existing = repo.findById(id).orElse(null);

		if (existing != null) {
			existing.setName(updatedProduct.getName());
			existing.setPrice(updatedProduct.getPrice());
			return repo.save(existing);
		}

		return null;
	}

	public void delete(int id) {
		repo.deleteById(id);
	}
}
