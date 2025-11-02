package com.gabryel.biblioteca.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.gabryel.biblioteca.model.AuthorModel;

@Repository
public interface AuthorRepository extends JpaRepository<AuthorModel, UUID>{
	Optional<AuthorModel> findByAuthorNameContainingIgnoreCase(String name);
}
