package dev.barua.tienda_online.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "PEDIDO")
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode(callSuper = false)

public class Pedido extends Base{
    // info de cliente cliente
    @Column(name = "NOMBRE_CLIENTE", nullable = false)
    private String nombreCliente;

    @Column(name = "TELEFONO", nullable = false)
    private String telefono;

    @Column(name = "EMAIL", nullable = false)
    private String email;

    // Pedido
    @Column(name = "ESTADO", nullable = false)
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private EstadoPedido estado = EstadoPedido.PENDIENTE;

    @Column(name = "TOTAL", nullable = false, precision = 12, scale = 2)
    private BigDecimal total;

    @OneToMany(cascade = {CascadeType.ALL}, orphanRemoval = true)
    @JoinColumn(name = "pedido_id", nullable = false)
    @Builder.Default
    private List<DetallePedido> detalles = new ArrayList<>();
}
