package com.gabryel.biblioteca.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gabryel.biblioteca.dto.request.AuthorRequestDTO;
import com.gabryel.biblioteca.dto.response.AuthorResponseDTO;
import com.gabryel.biblioteca.exception.AuthorException;
import com.gabryel.biblioteca.mapper.AuthorMapper;
import com.gabryel.biblioteca.model.AuthorModel;
import com.gabryel.biblioteca.repository.AuthorRepository;

@Service
public class AuthorService {

	@Autowired
	private AuthorRepository reposiory;
	
	public AuthorResponseDTO toCreate(AuthorRequestDTO dto) {
		Optional<AuthorModel> existingAuthor = reposiory.findByAuthorNameContainingIgnoreCase(dto.name());
		if(existingAuthor.isEmpty())
			throw new AuthorException("Author with name: '" + dto.name() + "' do not found");
		AuthorModel author = AuthorMapper.toModel(dto);
		AuthorModel saved = reposiory.save(author);
		return AuthorMapper.toDTO(saved);
	}
}
