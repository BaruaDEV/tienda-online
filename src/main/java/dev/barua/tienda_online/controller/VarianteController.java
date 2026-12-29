package dev.barua.tienda_online.controller;

import dev.barua.tienda_online.dto.VarianteRequest;
import dev.barua.tienda_online.entity.Producto;
import dev.barua.tienda_online.entity.Variante;
import dev.barua.tienda_online.repository.ProductoRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import dev.barua.tienda_online.repository.VarianteRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/productos/{productoId}/variantes")
@RequiredArgsConstructor

public class VarianteController {

    private final VarianteRepository varianteRepository;
    private final ProductoRepository productoRepository;


    @PostMapping
    public Variante save(@PathVariable Long productoId, @Valid @RequestBody VarianteRequest request){
        Producto producto = productoRepository.findById(productoId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Producto no encontrado"));
        Variante variante = Variante.builder()
                .nombre(request.nombre())
                .precio(request.precio())
                .stock(request.stock())
                .producto(producto)
                .build();
        return varianteRepository.save(variante);
    }

    @GetMapping
    public List<Variante> findByProducto(@PathVariable Long productoId){
        return varianteRepository.findByProductoId(productoId);
    }
}
