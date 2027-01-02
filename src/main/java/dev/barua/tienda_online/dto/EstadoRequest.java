package dev.barua.tienda_online.dto;

import dev.barua.tienda_online.entity.EstadoPedido;
import jakarta.validation.constraints.NotNull;

public record EstadoRequest(
        @NotNull(message = "El estado es obligatorio")
        EstadoPedido estado
) {
}
