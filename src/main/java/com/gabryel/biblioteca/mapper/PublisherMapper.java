package com.gabryel.biblioteca.mapper;

import com.gabryel.biblioteca.dto.request.PublisherRequestDTO;
import com.gabryel.biblioteca.dto.response.PublisherResponseDTO;
import com.gabryel.biblioteca.model.PublisherModel;

public class PublisherMapper {

	public static PublisherModel toModel(PublisherRequestDTO dto) {
		PublisherModel model = new PublisherModel();
		model.setName(dto.name());
		return model;
	}
	
	public static PublisherResponseDTO toDTO(PublisherModel model) {
		PublisherResponseDTO dto = new PublisherResponseDTO(model.getId(), model.getName());
		return dto;
	}
}
