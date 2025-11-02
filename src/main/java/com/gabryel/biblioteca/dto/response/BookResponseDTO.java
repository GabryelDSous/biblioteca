package com.gabryel.biblioteca.dto.response;

import java.time.LocalDate;
import java.util.UUID;

public record BookResponseDTO(UUID id, String name, LocalDate publicDate) {
}
