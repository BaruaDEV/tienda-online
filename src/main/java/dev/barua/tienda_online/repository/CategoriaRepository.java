package dev.barua.tienda_online.repository;

import dev.barua.tienda_online.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CategoriaRepository extends JpaRepository<Categoria,Long>{

    List<Categoria> findByEliminadoFalse();
    Optional<Categoria> findByIdAndEliminadoFalse(Long id);
    boolean existsByNombreIgnoreCaseAndEliminadoFalse(String nombre);
    boolean existsByNombreIgnoreCaseAndEliminadoFalseAndIdNot(String nombre, Long id);
}

