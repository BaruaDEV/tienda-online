package dev.barua.tienda_online.service;

import dev.barua.tienda_online.dto.ItemPedidoRequest;
import dev.barua.tienda_online.dto.PedidoRequest;
import dev.barua.tienda_online.entity.DetallePedido;
import dev.barua.tienda_online.entity.EstadoPedido;
import dev.barua.tienda_online.entity.Pedido;
import dev.barua.tienda_online.entity.Variante;
import dev.barua.tienda_online.repository.PedidoRepository;
import dev.barua.tienda_online.repository.VarianteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final VarianteRepository varianteRepository;

    public List<Pedido> listar(){return pedidoRepository.findAllByOrderByCreatedAtDesc();}

    public Pedido buscarPorId(Long id){
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Pedido no encontrado"));
    }

    @Transactional
    public Pedido crear(PedidoRequest request){
        Pedido pedido = Pedido.builder()
                .nombreCliente(request.nombreCliente())
                .telefono(request.telefono())
                .email(request.email())
                .build();

        // En orden para que dos compras no se traben entre sí
        List<ItemPedidoRequest> items = request.items().stream()
                .sorted(Comparator.comparing(ItemPedidoRequest::varianteId))
                .toList();

        BigDecimal total = BigDecimal.ZERO;
        for (ItemPedidoRequest item : items) {
            Variante variante = buscarParaVender(item.varianteId());
            String nombre = variante.getProducto().getNombre() + " - " + variante.getNombre();

            if (variante.getStock() < item.cantidad()){
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT, "Stock insuficiente de " + nombre);
            }
            variante.setStock(variante.getStock() - item.cantidad());

            pedido.getDetalles().add(DetallePedido.builder()
                    .variante(variante)
                    .nombreProducto(nombre)
                    .precioUnitario(variante.getPrecio())
                    .cantidad(item.cantidad())
                    .build());

            total = total.add(variante.getPrecio()
                    .multiply(BigDecimal.valueOf(item.cantidad())));
        }
        pedido.setTotal(total);
        return pedidoRepository.save(pedido);
    }

    private Variante buscarParaVender(Long id){
        return varianteRepository.findByIdAndEliminadoFalse(id)
                .filter(v -> !v.getProducto().isEliminado() && v.getProducto().isDisponible())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Variante no encontrada"));
    }

    @Transactional
    public Pedido cambiarEstado(Long id, EstadoPedido nuevo){
        Pedido pedido = pedidoRepository.findByIdAndEliminadoFalse(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Pedido  no encontrado"));

        if (!pedido.getEstado().puedePasarA(nuevo)){
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Un pedido " + pedido.getEstado() + " no puede pasar a: " + nuevo);
        }

        if (nuevo == EstadoPedido.CANCELADO){
            for (DetallePedido d : pedido.getDetalles()){
                varianteRepository.devolverStock(
                        d.getVariante().getId(), d.getCantidad());
            }
        }
        pedido.setEstado(nuevo);
        return pedidoRepository.save(pedido);
    }

}
