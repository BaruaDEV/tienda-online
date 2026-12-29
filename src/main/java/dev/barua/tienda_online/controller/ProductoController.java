package dev.barua.tienda_online.controller;

import dev.barua.tienda_online.dto.ProductoRequest;
import dev.barua.tienda_online.entity.Categoria;
import dev.barua.tienda_online.entity.Producto;
import dev.barua.tienda_online.repository.CategoriaRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import dev.barua.tienda_online.repository.ProductoRepository;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
@RequiredArgsConstructor

public class ProductoController {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;

    // Crear Categorias y Productos
    @PostMapping
    public Producto save(@Valid @RequestBody ProductoRequest request){
        Categoria categoria = categoriaRepository.findById(request.categoriaId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Categoria no encontrada"));
        Producto producto = Producto.builder()
                .nombre(request.nombre())
                .descripcion(request.descripcion())
                .imagen(request.imagen())
                .categoria(categoria)
                .build();
        return productoRepository.save(producto);
    }

    // Buscar y traer productos
    @GetMapping
    public List<Producto> findAll(){
        return productoRepository.findByEliminadoFalse();
    }

    // Baja lógica para eliminar producto
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id){
        Producto producto = productoRepository.findByIdAndEliminadoFalse(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Producto no encontrado"));
        producto.setEliminado(true);
        productoRepository.save(producto);
    }

    // Modificar Productos
    @PutMapping("/{id}")
    public Producto update(@PathVariable Long id, @Valid @RequestBody ProductoRequest request){
        Producto producto = productoRepository.findByIdAndEliminadoFalse(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Producto no encontrado"));
        Categoria categoria = categoriaRepository.findById(request.categoriaId())
                        .orElseThrow(() -> new ResponseStatusException(
                                HttpStatus.NOT_FOUND, "Categoria no encontrada"));

        producto.setNombre(request.nombre());
        producto.setDescripcion(request.descripcion());
        producto.setImagen(request.imagen());
        producto.setCategoria(categoria);
        return productoRepository.save(producto);
    }



}
