package dev.barua.tienda_online.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ProductoRequest (
        @NotBlank String nombre,
        @NotBlank String descripcion,
        String imagen,
        @NotNull Long categoriaId
){
}
