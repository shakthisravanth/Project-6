package com.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class ProductRequestDTO {

	// Apply a validation annotation to ensure the product name is not null and not empty
	// Provide a custom validation message: "Product name is required"
	private String name;

	// Apply a validation annotation to ensure the price value is at least 1
	// Provide a custom validation message: "Price must be greater than 0"
	private double price;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}
}