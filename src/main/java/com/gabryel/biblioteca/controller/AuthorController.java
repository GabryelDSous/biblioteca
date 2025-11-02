package com.gabryel.biblioteca.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gabryel.biblioteca.dto.request.AuthorRequestDTO;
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
}
