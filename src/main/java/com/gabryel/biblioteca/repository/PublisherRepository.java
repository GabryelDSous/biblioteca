package com.gabryel.biblioteca.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.gabryel.biblioteca.model.PublisherModel;

@Repository
public interface PublisherRepository extends JpaRepository<PublisherModel, UUID>{
	Optional<PublisherRepository> findByNameContainingIgnoreCase(String name);
}
