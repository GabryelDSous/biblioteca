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

import com.gabryel.biblioteca.dto.request.AuthorRequestDTO;
import com.gabryel.biblioteca.dto.request.get.author.AuthorRequestGetIdDTO;
import com.gabryel.biblioteca.dto.request.get.author.AuthorRequestGetNameDTO;
import com.gabryel.biblioteca.dto.response.AuthorResponseDTO;
import com.gabryel.biblioteca.service.AuthorService;

import jakarta.validation.Valid;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/authors")
public class AuthorController {
	
	@Autowired
	private AuthorService service;

	@PostMapping
	public ResponseEntity<AuthorResponseDTO> toCreate(@RequestBody @Valid AuthorRequestDTO dto){
		return ResponseEntity.ok(service.toCreate(dto));
	}
	
	@GetMapping
	public ResponseEntity<List<AuthorResponseDTO>> toListAll(){
		return ResponseEntity.ok(service.toListAll());
	}
	
	@PostMapping("/find-name")
	public ResponseEntity<AuthorResponseDTO> toFindAuthorByName(@RequestBody @Valid
			AuthorRequestGetNameDTO dto){
		return ResponseEntity.ok(service.toFindAuthorByName(dto));
	}
	
	@PutMapping
	public ResponseEntity<AuthorResponseDTO> toUpdate(@RequestBody @Valid 
			AuthorRequestGetIdDTO dto){
		return ResponseEntity.ok(service.toUpdate(dto));
	}
	
	@DeleteMapping
	public ResponseEntity<String> toDelete(@RequestBody @Valid AuthorRequestGetIdDTO dto){
		service.toDelete(dto);
		return ResponseEntity.ok("Successfully deleted");
	}
}
