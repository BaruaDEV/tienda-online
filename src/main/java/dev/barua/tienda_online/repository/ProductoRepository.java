package dev.barua.tienda_online.repository;

import dev.barua.tienda_online.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface ProductoRepository extends JpaRepository<Producto,Long>{

}
