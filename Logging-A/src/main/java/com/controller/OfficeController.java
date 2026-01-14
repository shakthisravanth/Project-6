package com.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/office")
public class OfficeController {

	// Create a private static final Logger variable
	// Use LoggerFactory to get the logger instance
	// Pass the current controller class name inside getLogger()

	@GetMapping("/enter")
	public String enterOffice() {

		// Use the logger to print an informational message
		// The message should indicate that the employee has entered the office

		return "Welcome to the office";
	}

	@GetMapping("/exit")
	public String exitOffice() {

		// Use the logger to print an informational message
		// The message should indicate that the employee has left the office

		return "Goodbye, see you tomorrow";
	}
}