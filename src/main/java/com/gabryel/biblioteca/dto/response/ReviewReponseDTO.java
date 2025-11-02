package com.gabryel.biblioteca.dto.response;

import java.util.UUID;

public class ReviewReponseDTO {

	private UUID id;
	
	private String comment;

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}
}
