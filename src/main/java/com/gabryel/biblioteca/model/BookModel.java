package com.gabryel.biblioteca.model;

import java.io.Serializable; 
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
@Entity
@Table(name = "tb_book")
public class BookModel implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;
	
	@Column(nullable = false, length = 150, name = "book_name")
	private String bookName;
	
	@Column(nullable = false, name = "publication_data")
	private LocalDate publicationData;
	
	// publisher - editora relacionamento ManyToOne
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "publisher_id")
	private PublisherModel publisher;
	
	// author - autores ManyToMany
	@ManyToMany(fetch = FetchType.LAZY)
	@JoinTable(
			name = "tb_book_author",
			joinColumns =  @JoinColumn(name = "book_id"),
			inverseJoinColumns = @JoinColumn(name = "book_author")
			)
	Set<AuthorModel> authors = new HashSet<AuthorModel>();
	
	// review - OneToMany
	@OneToMany(mappedBy = "book", cascade = CascadeType.ALL)
	private List<ReviewModel> reviews = new ArrayList<ReviewModel>();

	// Getters and Setters
	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getBookName() {
		return bookName;
	}

	public void setBookName(String bookName) {
		this.bookName = bookName;
	}

	public LocalDate getPublicationData() {
		return publicationData;
	}

	public void setPublicationData(LocalDate publicationData) {
		this.publicationData = publicationData;
	}

	public PublisherModel getPublisher() {
		return publisher;
	}

	public void setPublisher(PublisherModel publisher) {
		this.publisher = publisher;
	}

	public Set<AuthorModel> getAuthors() {
		return authors;
	}

	public void setAuthors(Set<AuthorModel> authors) {
		this.authors = authors;
	}

	public List<ReviewModel> getReviews() {
		return reviews;
	}

	public void setReviews(List<ReviewModel> reviews) {
		this.reviews = reviews;
	}
}
