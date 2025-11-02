package com.gabryel.biblioteca.dto.request;

import jakarta.validation.constraints.NotBlank;

public class PublisherRequestDTO {
	
	@NotBlank
	private String name;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
}
