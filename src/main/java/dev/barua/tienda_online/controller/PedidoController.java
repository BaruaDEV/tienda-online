package dev.barua.tienda_online.controller;

import dev.barua.tienda_online.dto.PedidoRequest;
import dev.barua.tienda_online.entity.Pedido;
import dev.barua.tienda_online.service.PedidoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
public class PedidoController {

    private final PedidoService pedidoService;

    @PostMapping
    public Pedido save(@Valid @RequestBody PedidoRequest request) {
        return pedidoService.crear(request);
    }
}
