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

import com.gabryel.biblioteca.dto.request.PublisherRequestDTO;
import com.gabryel.biblioteca.dto.request.get.publisher.PublisherRequestGetIdDTO;
import com.gabryel.biblioteca.dto.request.get.publisher.PublisherRequestGetNameDTO;
import com.gabryel.biblioteca.dto.response.PublisherResponseDTO;
import com.gabryel.biblioteca.service.PublisherService;

import jakarta.validation.Valid;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/publishers")
public class PublisherController {

	@Autowired
	private PublisherService service;
	
	@PostMapping
	public ResponseEntity<PublisherResponseDTO> toCreate(@RequestBody @Valid PublisherRequestDTO dto) {
		return ResponseEntity.ok(service.toCreate(dto));
	}
	
	@GetMapping
	public ResponseEntity<List<PublisherResponseDTO>> toListAll(){
		return ResponseEntity.ok(service.toListAll());
	}
	
	@GetMapping("/find-name")
	public ResponseEntity<PublisherResponseDTO> toFindByName(@RequestBody @Valid PublisherRequestGetNameDTO dto){
		return ResponseEntity.ok(service.toFindByName(dto));
	}
	
	@PutMapping
	public ResponseEntity<PublisherResponseDTO> toUpdate(@RequestBody @Valid PublisherRequestGetIdDTO dto){
		return ResponseEntity.ok(service.toUpdate(dto));
	}
	
	@DeleteMapping
	public ResponseEntity<String> toDelete(@RequestBody @Valid PublisherRequestGetIdDTO dto){
		service.toDelete(dto);
		return ResponseEntity.ok("Successfully deleted");
	}
}