package com.gabryel.biblioteca.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(PublisherException.class)
	public ResponseEntity<ErrorResponse> handlePublisherException(PublisherException ex, HttpServletRequest request){
		ErrorResponse error = new ErrorResponse(
				LocalDateTime.now(), 
				HttpStatus.NOT_FOUND.value(),
				"Not Found", 
				ex.getMessage(), 
				request.getPathInfo());
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
	}

	@ExceptionHandler(BookException.class)
	public ResponseEntity<ErrorResponse> handleBookException(BookException ex, HttpServletRequest request){
		ErrorResponse error = new ErrorResponse(
				LocalDateTime.now(),
				HttpStatus.NOT_FOUND.value(), 
				"Not Found", 
				ex.getMessage(),
				request.getPathInfo());
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
	}
	
	@ExceptionHandler(AuthorException.class)
	public ResponseEntity<ErrorResponse> handleAuthorException(AuthorException ex, HttpServletRequest request){
		ErrorResponse error = new ErrorResponse(
				LocalDateTime.now(),
				HttpStatus.NOT_FOUND.value(), 
				"Not Found", 
				ex.getMessage(),
				request.getPathInfo());
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
	}
	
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
