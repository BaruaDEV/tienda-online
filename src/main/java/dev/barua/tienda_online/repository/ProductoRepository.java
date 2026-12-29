package dev.barua.tienda_online.repository;

import dev.barua.tienda_online.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto,Long>{

}
