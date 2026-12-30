package dev.barua.tienda_online.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;

@Entity
@Table(name = "DETALLE_PEDIDO")
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode(callSuper = false)

public class DetallePedido extends Base{

    @ManyToOne(optional = false)
    @JoinColumn(name = "variante_id", nullable = false)
    private Variante variante;

    @Column(name = "NOMBRE_PRODUCTO", nullable = false)
    private String nombreProducto;

    @Column(name = "PRECIO_UNITARIO",  nullable = false, precision = 12, scale = 2)
    private BigDecimal precioUnitario;

    @Column(name = "CANTIDAD",  nullable = false)
    private int cantidad;
}
