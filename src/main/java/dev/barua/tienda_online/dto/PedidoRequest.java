package dev.barua.tienda_online.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record PedidoRequest(
        @NotBlank(message = "El nombre del cliente es obligatorio")
        String nombreCliente,
        @NotBlank(message = "El telefono es obligatorio")
        String telefono,
        @NotBlank(message = "El email del cliente es obligatorio")
        @Email(message = "El email no es válido")
        String email,

        @NotEmpty(message = "El pedido no tiene productos")
        @Valid
        List<ItemPedidoRequest> items
) {
}
