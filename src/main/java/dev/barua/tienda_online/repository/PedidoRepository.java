package dev.barua.tienda_online.repository;

import dev.barua.tienda_online.entity.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
