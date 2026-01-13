package com.handler;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.exception.ErrorResponse;
import com.exception.ProductNotFoundException;

@ControllerAdvice
public class GlobalExceptionHandler {

	// ---------- HANDLE PRODUCT NOT FOUND EXCEPTION ----------

	// Create a method to handle ProductNotFoundException

	// Annotate the method with @ExceptionHandler for ProductNotFoundException.class

	// Method should accept two parameters:
	//   - ProductNotFoundException object
	//   - HttpServletRequest object

	// Inside the method:
	//   - Create an ErrorResponse object
	//   - Pass 404 as status code
	//   - Pass exception message
	//   - Pass request URI from HttpServletRequest

	// Return a ResponseEntity containing:
	//   - ErrorResponse object
	//   - HTTP status NOT_FOUND


	// ---------- HANDLE VALIDATION ERRORS ----------

	// Create a method to handle MethodArgumentNotValidException

	// Annotate the method with @ExceptionHandler for MethodArgumentNotValidException.class

	// Method should return ResponseEntity with Map<String, String>

	// Create a Map to store field name and error message

	// Get all field errors from BindingResult

	// Use a for loop to iterate through the list of FieldError

	// For each FieldError:
	//   - Get the field name
	//   - Get the default error message
	//   - Store them into the Map

	// Return ResponseEntity containing:
	//   - Map of errors
	//   - HTTP status BAD_REQUEST

}