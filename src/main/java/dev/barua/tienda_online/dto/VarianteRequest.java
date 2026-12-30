package dev.barua.tienda_online.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record VarianteRequest(
        @NotBlank (message = "El nombre es obligatorio")
        String nombre,

        @NotNull (message = "El precio es obligatorio")
        @Positive (message = "El número debe ser mayor a 0")
        BigDecimal precio,

        @NotNull (message = "El stock es obligatorio")
        @PositiveOrZero (message = "El número debe ser mayor o igual a 0")
        Integer stock
) {

}
