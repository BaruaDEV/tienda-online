package dev.barua.tienda_online.dto;

import java.util.Map;

public record ErrorResponse(
        int status,
        String mensaje,
        Map<String,String> campos
) {
}
