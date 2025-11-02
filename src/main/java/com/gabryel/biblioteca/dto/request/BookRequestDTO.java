package com.gabryel.biblioteca.dto.request;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

public class BookRequestDTO {

	@NotBlank
	private String name;
	
	@NotEmpty
	private LocalDate publicationData;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public LocalDate getPublicationData() {
		return publicationData;
	}

	public void setPublicationData(LocalDate publicationData) {
		this.publicationData = publicationData;
	}
}
