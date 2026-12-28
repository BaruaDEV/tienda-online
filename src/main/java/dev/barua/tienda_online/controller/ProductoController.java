package dev.barua.tienda_online.controller;

import dev.barua.tienda_online.entity.Producto;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import dev.barua.tienda_online.repository.ProductoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
@RequiredArgsConstructor

public class ProductoController {

    private final ProductoRepository productoRepository;

    @GetMapping
    public List<Producto> findAll(){
        return productoRepository.findAll();
    }

    @PostMapping
    public Producto save(@RequestBody Producto producto){
        return productoRepository.save(producto);
    }

}
