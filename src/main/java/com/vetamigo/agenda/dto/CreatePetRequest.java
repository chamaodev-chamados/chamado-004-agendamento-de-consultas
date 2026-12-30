package com.vetamigo.agenda.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreatePetRequest(
        @NotBlank(message = "é obrigatório") String name,
        @NotBlank(message = "é obrigatório") String species,
        @NotNull(message = "é obrigatório") Long tutorId) {
}
