package com.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import com.service.LoginService;

@RestController
@RequestMapping("/office")
public class OfficeController {

	private static final Logger log = LoggerFactory.getLogger(OfficeController.class);

	private final LoginService service;

	public OfficeController(LoginService service) {
		this.service = service;
	}


	// Create GET mapping for login

	// Accept name using path variable

	// Log an info message in controller

	// Call service login method and return result



	// Create GET mapping for logout

	// Accept name using path variable

	// Log an info message in controller

	// Call service logout method and return result

}
