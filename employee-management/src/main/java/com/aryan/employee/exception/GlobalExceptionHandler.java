package com.aryan.employee.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.MethodArgumentNotValidException;


@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ErrorResponse> handleValidationException(
	        MethodArgumentNotValidException ex) {

	    Map<String, String> validationErrors = new HashMap<>();

	    ex.getBindingResult().getFieldErrors().forEach(error -> {
	        validationErrors.put(
	                error.getField(),
	                error.getDefaultMessage()
	        );
	    });

	    ErrorResponse errorResponse = new ErrorResponse(
	            LocalDateTime.now(),
	            HttpStatus.BAD_REQUEST.value(),
	            "Validation failed",
	            validationErrors
	    );

	    return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
	}
}