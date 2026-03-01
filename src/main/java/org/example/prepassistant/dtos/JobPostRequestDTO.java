package org.example.prepassistant.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record JobPostRequestDTO(
        @NotBlank(message = "El título del puesto es obligatorio")
        String roleTitle,

        @NotBlank(message = "La descripción no puede estar vacía")
        @Size(min = 10, message = "La descripción debe tener al menos 10 caracteres")
        String jobDescription
) {}
