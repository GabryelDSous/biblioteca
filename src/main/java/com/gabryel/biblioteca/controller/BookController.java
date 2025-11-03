package com.gabryel.biblioteca.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gabryel.biblioteca.dto.request.BookRequestDTO;
import com.gabryel.biblioteca.dto.request.get.book.BookRequestGetIdDTO;
import com.gabryel.biblioteca.dto.request.get.book.BookRequestGetNameDTO;
import com.gabryel.biblioteca.dto.response.BookResponseDTO;
import com.gabryel.biblioteca.service.BookService;

import jakarta.validation.Valid;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/books")
public class BookController {

	@Autowired
	private BookService service;
	
	@PostMapping
	public ResponseEntity<BookResponseDTO> toCreate(@RequestBody @Valid BookRequestDTO dto){
		return ResponseEntity.ok(service.toCreate(dto));
	}
	
	@GetMapping
	public ResponseEntity<List<BookResponseDTO>> toListAll(){
		return ResponseEntity.ok(service.toListAll());
	}
	
	@PostMapping("/find-name")
	public ResponseEntity<List<BookResponseDTO>> toFindByName(@RequestBody @Valid BookRequestGetNameDTO dto){
		return ResponseEntity.ok(service.toFindByName(dto));
	}
	
	@PutMapping
	public ResponseEntity<BookResponseDTO> toUpdate(@RequestBody @Valid BookRequestGetIdDTO dto){
		return ResponseEntity.ok(service.toUpdate(dto));
	}
	
	@DeleteMapping
	public ResponseEntity<String> toDelete(@RequestBody @Valid BookRequestGetIdDTO dto){
		service.toDelete(dto);
		return ResponseEntity.ok("Successfully deleted");
	}
}
