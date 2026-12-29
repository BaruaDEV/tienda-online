package dev.barua.tienda_online.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record VarianteRequest(
        @NotBlank String nombre,
        @NotNull @Positive BigDecimal precio,
        @NotNull @PositiveOrZero Integer stock
) {

}
