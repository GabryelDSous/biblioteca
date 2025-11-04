package com.gabryel.biblioteca.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gabryel.biblioteca.dto.request.PublisherRequestDTO;
import com.gabryel.biblioteca.dto.request.get.publisher.PublisherRequestGetIdDTO;
import com.gabryel.biblioteca.dto.request.get.publisher.PublisherRequestGetNameDTO;
import com.gabryel.biblioteca.dto.response.PublisherResponseDTO;
import com.gabryel.biblioteca.exception.PublisherException;
import com.gabryel.biblioteca.mapper.PublisherMapper;
import com.gabryel.biblioteca.model.PublisherModel;
import com.gabryel.biblioteca.repository.PublisherRepository;

import jakarta.transaction.Transactional;

@Service
public class PublisherService {
	
	@Autowired
	private PublisherRepository repository;
	
	@Transactional
	public PublisherResponseDTO toCreate(PublisherRequestDTO dto) {
		Optional<PublisherModel> existingPublisher = repository.findByNameContainingIgnoreCase(dto.name());
		if(existingPublisher.isPresent())
			throw new PublisherException("Publisher with name: '" + existingPublisher.get().getName() + "' already exists");
		PublisherModel publisher = PublisherMapper.toModel(dto);
		PublisherModel saved = repository.save(publisher);
		return PublisherMapper.toDTO(saved);
	}
	
	public List<PublisherResponseDTO> toListAll() {
		List<PublisherModel> existingPublisher = repository.findAll();
		if(existingPublisher.isEmpty())
			throw new PublisherException("Publishers don't exist yet");
		return existingPublisher.stream()
				.map(PublisherMapper::toDTO)
				.toList();
	}
	
	public PublisherResponseDTO toFindByName(PublisherRequestGetNameDTO dto) {
		PublisherModel existingPublisher = repository.findByNameContainingIgnoreCase(dto.name())
				.orElseThrow(() -> new PublisherException("Publisher with name: '" + dto.name() + "' don't exists"));
		return PublisherMapper.toDTO(existingPublisher);
	}
	
	@Transactional
	public PublisherResponseDTO toUpdate(PublisherRequestGetIdDTO dto) {
		PublisherModel existingPublisher = repository.findById(dto.id())
				.orElseThrow(() -> new PublisherException("Publisher with id: [" + dto.id() + "] don't exists"));
		PublisherModel publisher = new PublisherModel();
		publisher.setId(dto.id());
		publisher.setName(dto.name());
		PublisherModel saved = repository.save(publisher);
		return PublisherMapper.toDTO(saved);
	}
	
	@Transactional
	public void toDelete(PublisherRequestGetIdDTO dto) {
		PublisherModel existingPublisher = repository.findById(dto.id())
				.orElseThrow(() -> new PublisherException("Publisher with id: [" + dto.id() + "] don't exists"));
		repository.delete(existingPublisher);
	}
}
