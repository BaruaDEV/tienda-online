package dev.barua.tienda_online.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "PRODUCTO")
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode(callSuper = false, exclude = {"disponible"})

public class Producto extends Base{

    @Column(name = "NOMBRE")
    private String nombre;

    @Column(name = "DESCRIPCION")
    private String descripcion;

    @Column(name = "IMAGEN")
    private String imagen;

    @Column(name = "DISPONIBLE")
    @Builder.Default
    private boolean disponible = true;

    @ManyToOne(optional = false)
    @JoinColumn(name = "categoria_id",  nullable = false)
    private Categoria categoria;

}
