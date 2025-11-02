package com.gabryel.biblioteca.model;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_publisher")
public class PublisherModel implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;
	
	@Column(nullable = false, unique = true, name = "publisher_name")
	private String name;
	
	// books - OneToMany
	@OneToMany(mappedBy = "publisher", fetch = FetchType.LAZY)
	Set<BookModel> books = new HashSet<BookModel>();

	// Getters and Setters
	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Set<BookModel> getBooks() {
		return books;
	}

	public void setBooks(Set<BookModel> books) {
		this.books = books;
	}
}
