package dev.barua.tienda_online.repository;

import dev.barua.tienda_online.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProductoRepository extends JpaRepository<Producto,Long>{

    List<Producto> findByEliminadoFalse();
    Optional<Producto> findByIdAndEliminadoFalse(Long id);
    boolean existsByCategoriaIdAndEliminadoFalse(Long categoriaId);

}
