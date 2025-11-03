package com.gabryel.biblioteca.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gabryel.biblioteca.dto.request.AuthorRequestDTO;
import com.gabryel.biblioteca.dto.request.get.author.AuthorRequestGetIdDTO;
import com.gabryel.biblioteca.dto.request.get.author.AuthorRequestGetNameDTO;
import com.gabryel.biblioteca.dto.response.AuthorResponseDTO;
import com.gabryel.biblioteca.exception.AuthorException;
import com.gabryel.biblioteca.mapper.AuthorMapper;
import com.gabryel.biblioteca.model.AuthorModel;
import com.gabryel.biblioteca.repository.AuthorRepository;

import jakarta.transaction.Transactional;

@Service
public class AuthorService {

	@Autowired
	private AuthorRepository reposiory;
	
	@Transactional
	public AuthorResponseDTO toCreate(AuthorRequestDTO dto) {
		Optional<AuthorModel> existingAuthor = reposiory.findByNameContainingIgnoreCase(dto.name());
		if(existingAuthor.isPresent())
			throw new AuthorException("Author with name: '" + dto.name() + "' already exists");
		AuthorModel author = AuthorMapper.toModel(dto);
		AuthorModel saved = reposiory.save(author);
		return AuthorMapper.toDTO(saved);
	}
	
	public List<AuthorResponseDTO> toListAll(){
		List<AuthorModel> existingAuthors = reposiory.findAll();
		if(existingAuthors.isEmpty())
			throw new AuthorException("no authors yet");
		return existingAuthors.stream()
				.map(AuthorMapper::toDTO)
				.toList();
	}
	
	public AuthorResponseDTO toFindAuthorByName(AuthorRequestGetNameDTO dto) {
		AuthorModel existingAuthors = reposiory.findByNameContainingIgnoreCase(dto.name())
				.orElseThrow(() -> new AuthorException("Author with name: '" + 
							dto.name() + "' do not exists"));
		return AuthorMapper.toDTO(existingAuthors);
	}

	@Transactional
	public AuthorResponseDTO toUpdate(AuthorRequestGetIdDTO dto) {
		Optional<AuthorModel> existingAuthors = reposiory.findById(dto.id());
		if(existingAuthors.isEmpty())
			throw new AuthorException("Author with id: '" +  dto.id() + "' do not exists");
		
		AuthorModel author = new AuthorModel();
		author.setId(dto.id());
		author.setAuthorName(dto.name());
		AuthorModel saved = reposiory.save(author);
		return AuthorMapper.toDTO(saved);
	}
	
	@Transactional
	public void toDelete(AuthorRequestGetIdDTO dto) {
		Optional<AuthorModel> existingAuthor = reposiory.findById(dto.id());
		if(existingAuthor.isEmpty())
			throw new AuthorException("Author with id: '" +  dto.id() + "' do not exists");
		reposiory.deleteById(dto.id());
	}
}
