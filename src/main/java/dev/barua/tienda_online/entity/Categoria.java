package dev.barua.tienda_online.entity;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.*;
import lombok.experimental.SuperBuilder;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.AllArgsConstructor;
import lombok.Setter;
import lombok.Getter;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "CATEGORIA")
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString
@EqualsAndHashCode(callSuper = false)

public class Categoria extends Base{

    @Column(name = "NOMBRE",  nullable = false)
    private String nombre;

    @Column(name = "DESCRIPCION")
    private String descripcion;
}
