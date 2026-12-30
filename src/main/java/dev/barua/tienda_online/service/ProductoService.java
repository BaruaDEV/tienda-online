package dev.barua.tienda_online.service;

import dev.barua.tienda_online.dto.ProductoRequest;
import dev.barua.tienda_online.entity.Categoria;
import dev.barua.tienda_online.entity.Producto;
import dev.barua.tienda_online.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor

public class ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaService categoriaService;

    public List<Producto> listar(){
        return productoRepository.findByEliminadoFalse();
    }

    public Producto buscarPorId(Long id){
        return productoRepository.findByIdAndEliminadoFalse(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Producto no encontrado"));
    }

    // Metodo: crear producto. Lo manda al controller
    public Producto crear(ProductoRequest request){
        Categoria categoria = categoriaService.buscarPorId(request.categoriaId());
        Producto producto = Producto.builder()
                .nombre(request.nombre())
                .descripcion(request.descripcion())
                .imagen(request.imagen())
                .categoria(categoria)
                .build();
        return productoRepository.save(producto);
    }

    // Metodo: actualizar producto. Lo manda al controller
    public Producto actualizar(Long id, ProductoRequest request){
        Producto producto = buscarPorId(id);
        Categoria categoria = categoriaService.buscarPorId(request.categoriaId());

        producto.setNombre(request.nombre());
        producto.setDescripcion(request.descripcion());
        producto.setImagen(request.imagen());
        producto.setCategoria(categoria);
        return productoRepository.save(producto);
    }

    // Metodo: eliminar producto. Lo manda al controller
    public void eliminar(Long id){
        Producto producto = buscarPorId(id);
        producto.setEliminado(true);
        productoRepository.save(producto);
    }
}
