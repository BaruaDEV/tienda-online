package dev.barua.tienda_online.dto;

import jakarta.validation.constraints.NotBlank;

public record CategoriaRequest(
        @NotBlank (message = "El nombre es obligatorio") String nombre,
        String descripcion
) {
}
