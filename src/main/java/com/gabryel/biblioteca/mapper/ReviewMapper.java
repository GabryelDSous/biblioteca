package com.gabryel.biblioteca.mapper;

import com.gabryel.biblioteca.dto.request.ReviewRequestDTO;
import com.gabryel.biblioteca.dto.response.ReviewReponseDTO;
import com.gabryel.biblioteca.model.ReviewModel;

public class ReviewMapper {

	public static ReviewModel toModel(ReviewRequestDTO dto) {
		ReviewModel model = new ReviewModel();
		model.setComment(dto.comment());
		return model;
	}
	
	public static ReviewReponseDTO toDTO(ReviewModel model) {
		ReviewReponseDTO dto = new ReviewReponseDTO(model.getId(), model.getComment());
		return dto;
	}
}