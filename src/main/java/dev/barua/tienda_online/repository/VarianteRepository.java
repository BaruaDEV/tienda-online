package dev.barua.tienda_online.repository;

import dev.barua.tienda_online.entity.Variante;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface VarianteRepository extends JpaRepository<Variante,Long> {

    List<Variante> findByProductoIdAndEliminadoFalse(Long productoId);

    Optional<Variante> findByIdAndProductoIdAndEliminadoFalse(Long id, Long productoId);
}
