package com.gabryel.biblioteca.dto.response;

import java.time.LocalDate;
import java.util.UUID;

public class BookResponseDTO {

	private UUID id;
	
	private String name;
	
	private LocalDate publicDate;

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public LocalDate getPublicDate() {
		return publicDate;
	}

	public void setPublicDate(LocalDate publicDate) {
		this.publicDate = publicDate;
	}
}
