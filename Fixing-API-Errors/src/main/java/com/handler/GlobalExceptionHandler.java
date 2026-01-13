package com.handler;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.exception.ErrorResponse;
import com.exception.ProductNotFoundException;

// Annotate the class with @ControllerAdvice to handle exceptions globally
public class GlobalExceptionHandler {

	// Create a method to handle ProductNotFoundException

	// Annotate the method with @ExceptionHandler and pass ProductNotFoundException.class

	// Accept two parameters in the method:
	//   - ProductNotFoundException object
	//   - HttpServletRequest object

	// Inside the method:
	//   - Create an ErrorResponse object
	//   - Pass status code 404
	//   - Pass exception message
	//   - Pass request URI from HttpServletRequest

	// Return ResponseEntity with:
	//   - ErrorResponse object
	//   - HTTP status NOT_FOUND

}