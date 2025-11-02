package com.gabryel.biblioteca.mapper;

import com.gabryel.biblioteca.dto.request.AuthorRequestDTO;
import com.gabryel.biblioteca.dto.response.AuthorResponseDTO;
import com.gabryel.biblioteca.model.AuthorModel;

public class AuthorMapper {

	public static AuthorModel toModel(AuthorRequestDTO dto) {
		AuthorModel model = new AuthorModel();
		model.setAuthorName(dto.name());
		return model;
	}
	
	public static AuthorResponseDTO toDTO(AuthorModel model) {
		AuthorResponseDTO dto = new AuthorResponseDTO(model.getId(), model.getAuthorName());
		return dto;
	}
}
