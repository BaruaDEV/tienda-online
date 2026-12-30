package dev.barua.tienda_online.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ProductoRequest (
        @NotBlank (message = "El nombre es obligatorio") String nombre,
        String descripcion,
        String imagen,
        @NotNull (message = "La categoria es obligatoria") Long categoriaId
){
}
