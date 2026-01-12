package com.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class ProductRequestDTO {

	// Apply a validation annotation to ensure the product name is not empty
	// Add a custom message: "Product name is required"

	// Declare a String variable to store the product name

	// Apply a validation annotation to ensure the price is greater than 0
	// Add a custom message: "Price must be greater than 0"

	// Declare a double variable to store the product price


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
