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

	@PostMapping
	public ProductResponseDTO addProduct(@Valid @RequestBody ProductRequestDTO dto) {

		Product product = new Product();
		product.setName(dto.getName());
		product.setPrice(dto.getPrice());

		Product saved = service.save(product);

		ProductResponseDTO response = new ProductResponseDTO();
		response.setId(saved.getId());
		response.setName(saved.getName());
		response.setPrice(saved.getPrice());

		return response;
	}

	@GetMapping
	public List<ProductResponseDTO> getAllProducts() {

		List<Product> products = service.getAll();
		List<ProductResponseDTO> responseList = new ArrayList<>();

		for (Product p : products) {
			ProductResponseDTO dto = new ProductResponseDTO();
			dto.setId(p.getId());
			dto.setName(p.getName());
			dto.setPrice(p.getPrice());
			responseList.add(dto);
		}

		return responseList;
	}

	@GetMapping("/{id}")
	public ProductResponseDTO getProduct(@PathVariable int id) {

		Product p = service.getById(id);

		ProductResponseDTO dto = new ProductResponseDTO();
		dto.setId(p.getId());
		dto.setName(p.getName());
		dto.setPrice(p.getPrice());

		return dto;
	}

	@PutMapping("/{id}")
	public ProductResponseDTO updateProduct(@PathVariable int id, @Valid @RequestBody ProductRequestDTO dto) {

		Product product = new Product();
		product.setName(dto.getName());
		product.setPrice(dto.getPrice());

		Product updated = service.update(id, product);

		ProductResponseDTO response = new ProductResponseDTO();
		response.setId(updated.getId());
		response.setName(updated.getName());
		response.setPrice(updated.getPrice());

		return response;
	}

	@DeleteMapping("/{id}")
	public String deleteProduct(@PathVariable int id) {
		service.delete(id);
		return "Product deleted with id: " + id;
	}
}