package dev.barua.tienda_online.controller;

import dev.barua.tienda_online.dto.EstadoRequest;
import dev.barua.tienda_online.dto.PedidoRequest;
import dev.barua.tienda_online.entity.EstadoPedido;
import dev.barua.tienda_online.entity.Pedido;
import dev.barua.tienda_online.service.PedidoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
public class PedidoController {

    private final PedidoService pedidoService;

    @PostMapping
    public Pedido save(@Valid @RequestBody PedidoRequest request) {
        return pedidoService.crear(request);
    }

    @GetMapping
    public List<Pedido> findAll() { return pedidoService.listar();}

    @GetMapping("/{id}")
    public Pedido findById(@PathVariable Long id) { return pedidoService.buscarPorId(id);}

    @PatchMapping("/{id}/estado")
    public Pedido update(@PathVariable Long id, @Valid @RequestBody EstadoRequest request) {
        return pedidoService.cambiarEstado(id, request.estado());}
}
