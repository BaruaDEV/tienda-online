package dev.barua.tienda_online.repository;

import dev.barua.tienda_online.entity.Variante;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import java.util.List;
import java.util.Optional;

public interface VarianteRepository extends JpaRepository<Variante,Long> {

    List<Variante> findByProductoIdAndEliminadoFalse(Long productoId);

    Optional<Variante> findByIdAndProductoIdAndEliminadoFalse(Long id, Long productoId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<Variante> findByIdAndEliminadoFalse(Long id);
}
