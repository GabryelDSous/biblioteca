package com.gabryel.biblioteca.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(RuntimeException.class)
	public ResponseEntity<ErrorResponse> handleRuntimeException(RuntimeException ex, HttpServletRequest request){
		ErrorResponse error = new ErrorResponse(LocalDateTime.now(),
				HttpStatus.BAD_REQUEST.value(), 
				"Bad request", 
				ex.getMessage(), 
				request.getPathInfo());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
	}
}
