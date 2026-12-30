package dev.barua.tienda_online.service;

import dev.barua.tienda_online.dto.ProductoRequest;
import dev.barua.tienda_online.entity.Categoria;
import dev.barua.tienda_online.entity.Producto;
import dev.barua.tienda_online.repository.CategoriaRepository;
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
    private final CategoriaRepository categoriaRepository;

    public List<Producto> listar(){
        return productoRepository.findByEliminadoFalse();
    }

    public Producto buscarPorId(Long id){
        return productoRepository.findByIdAndEliminadoFalse(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Producto no encontrado"));
    }


    private Categoria buscarCategoria(Long id){
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Categoria no encontrada"));
    }

    public Producto crear(ProductoRequest request){
        Categoria categoria = buscarCategoria(request.categoriaId());
        Producto producto = Producto.builder()
                .nombre(request.nombre())
                .descripcion(request.descripcion())
                .imagen(request.imagen())
                .categoria(categoria)
                .build();
        return productoRepository.save(producto);
    }

    public Producto actualizar(Long id, ProductoRequest request){
        Producto producto = buscarPorId(id);
        Categoria categoria = buscarCategoria(request.categoriaId());

        producto.setNombre(request.nombre());
        producto.setDescripcion(request.descripcion());
        producto.setImagen(request.imagen());
        producto.setCategoria(categoria);
        return productoRepository.save(producto);
    }

    public void eliminar(Long id){
        Producto producto = buscarPorId(id);
        producto.setEliminado(true);
        productoRepository.save(producto);
    }
}
