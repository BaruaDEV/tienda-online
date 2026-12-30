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
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/productos/{productoId}/variantes")
@RequiredArgsConstructor

public class VarianteController {

    private final VarianteRepository varianteRepository;
    private final ProductoRepository productoRepository;

    // Crear: categorias, productos (VARIANTES).
    @PostMapping
    public Variante save(@PathVariable Long productoId, @Valid @RequestBody VarianteRequest request){
        Producto producto = productoRepository.findByIdAndEliminadoFalse(productoId)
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

    //  Traer, mostrar: categotias, productos (VARIANTES).
    @GetMapping
    public List<Variante> findByProducto(@PathVariable Long productoId){
        return varianteRepository.findByProductoIdAndEliminadoFalse(productoId);
    }

    // Modificar: categorias, productos (VARIANTES).
    @PutMapping("/{id}")
    public Variante update(@PathVariable Long id,@PathVariable Long productoId, @Valid @RequestBody VarianteRequest request){
        Variante variante = varianteRepository.findByIdAndProductoIdAndEliminadoFalse(id,productoId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Variante no encontrado"));
        variante.setNombre(request.nombre());
        variante.setPrecio(request.precio());
        variante.setStock(request.stock());
        return varianteRepository.save(variante);
    }

    // Baja lógica: elimina un producto, categoria (VARIANTES).
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id, @PathVariable Long productoId){
        Variante variante = varianteRepository.findByIdAndProductoIdAndEliminadoFalse(id, productoId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Producto no encontrado"));
        variante.setEliminado(true);
        varianteRepository.save(variante);
    }

}
