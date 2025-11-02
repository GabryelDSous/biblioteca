package com.gabryel.biblioteca.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.gabryel.biblioteca.model.BookModel;
import com.gabryel.biblioteca.model.PublisherModel;

@Repository
public interface BookRepository extends JpaRepository<BookModel, UUID>{
	List<BookModel> findByBookNameContainingIgnoreCase(String name);
}
