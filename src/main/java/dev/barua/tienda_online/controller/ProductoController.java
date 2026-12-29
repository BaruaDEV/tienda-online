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

    @GetMapping
    public List<Producto> findAll(){
        return productoRepository.findAll();
    }

}
