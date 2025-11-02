package com.gabryel.biblioteca.dto.request;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

public record BookRequestDTO(String name, LocalDate publicationData) {
}
