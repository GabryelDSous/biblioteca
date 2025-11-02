package com.gabryel.biblioteca.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.gabryel.biblioteca.model.ReviewModel;


@Repository
public interface ReviewRepository extends JpaRepository<ReviewModel, UUID>{
	
}
