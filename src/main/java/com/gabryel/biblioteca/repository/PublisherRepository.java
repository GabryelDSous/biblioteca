package com.gabryel.biblioteca.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PublisherRepository extends JpaRepository<PublisherRepository, UUID>{
	Optional<PublisherRepository> findByNameContainingIgnoreCase(String name);
}
