package com.gabryel.biblioteca.dto.request;

import jakarta.validation.constraints.NotBlank;

public class ReviewRequestDTO {
	
	@NotBlank
	private String comment;

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}
}