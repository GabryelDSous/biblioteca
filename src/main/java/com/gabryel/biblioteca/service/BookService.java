package com.gabryel.biblioteca.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gabryel.biblioteca.dto.request.BookRequestDTO;
import com.gabryel.biblioteca.dto.request.get.book.BookRequestGetIdDTO;
import com.gabryel.biblioteca.dto.request.get.book.BookRequestGetNameDTO;
import com.gabryel.biblioteca.dto.response.BookResponseDTO;
import com.gabryel.biblioteca.exception.BookException;
import com.gabryel.biblioteca.mapper.BookMapper;
import com.gabryel.biblioteca.model.BookModel;
import com.gabryel.biblioteca.repository.BookRepository;

import jakarta.transaction.Transactional;

@Service
public class BookService {
	
	@Autowired
	private BookRepository repository;
	
	@Transactional
	public BookResponseDTO toCreate(BookRequestDTO dto) {
		List<BookModel> existingBook = repository.findByNameContainingIgnoreCase(dto.name());
		if(!existingBook.isEmpty())
			throw new BookException("book already exists");
		BookModel book = BookMapper.toModel(dto);
		BookModel saved = repository.save(book);
		return BookMapper.toDTO(saved);
	}
	
	public List<BookResponseDTO> toListAll() {
		List<BookModel> existingBooks = repository.findAll();
		if(existingBooks.isEmpty())
			throw new BookException("books don't exist yet");
		return existingBooks.stream()
				.map(BookMapper::toDTO)
				.toList();
	}
	
	public List<BookResponseDTO> toFindByName(BookRequestGetNameDTO dto) {
		List<BookModel> existingBooks = repository.findByNameContainingIgnoreCase(dto.name());
		if(existingBooks.isEmpty())
			throw new BookException("Book '" + dto.name() + "' could not be found");
		return existingBooks
				.stream()
				.map(BookMapper::toDTO)
				.toList();
	}
	
	@Transactional
	public BookResponseDTO toUpdate(BookRequestGetIdDTO dto) {
		BookModel existingBook = repository.findById(dto.id())
				.orElseThrow(() -> new BookException("Book could not be found"));
		if(dto.id().equals(existingBook.getId()) &&
			dto.name().equals(existingBook.getBookName()) &&
					dto.publicationData().equals(existingBook.getPublicationData()))
				throw new RuntimeException("no update"); 
		BookModel book = new BookModel();
		book.setId(dto.id());
		book.setBookName(dto.name());
		book.setPublicationData(dto.publicationData());
		BookModel saved = repository.save(book);
		return BookMapper.toDTO(saved);
	}
	
	@Transactional
	public void toDelete(BookRequestGetIdDTO dto) {
		BookModel existingBook = repository.findById(dto.id())
				.orElseThrow(() -> new BookException("Book could not be found"));
		repository.delete(existingBook);
	}
}
