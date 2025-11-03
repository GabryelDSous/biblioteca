package com.gabryel.biblioteca.dto.request.get.book;

import java.time.LocalDate; 
import java.util.UUID;

public record BookRequestGetIdDTO(UUID id, String name, LocalDate publicationData) {

}
