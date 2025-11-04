package com.gabryel.biblioteca.mapper;

import com.gabryel.biblioteca.dto.request.BookRequestDTO;
import com.gabryel.biblioteca.dto.response.BookResponseDTO;
import com.gabryel.biblioteca.model.BookModel;

public class BookMapper {

	public static BookModel toModel(BookRequestDTO dto) {
		BookModel model = new BookModel();
		model.setName(dto.name());
		model.setPublicationData(dto.publicationData());
		return model;
	}
	
	public static BookResponseDTO toDTO(BookModel model) {
		BookResponseDTO dto = new BookResponseDTO(model.getId(), model.getName(), model.getPublicationData());
		return dto;
	}
}
