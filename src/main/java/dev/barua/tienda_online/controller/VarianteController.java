package dev.barua.tienda_online.controller;

import dev.barua.tienda_online.dto.VarianteRequest;
import dev.barua.tienda_online.entity.Variante;
import dev.barua.tienda_online.service.VarianteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos/{productoId}/variantes")
@RequiredArgsConstructor

public class VarianteController {

    private final VarianteService varianteService;

    // Crear: productos (VARIANTES). Llama al metodo en service
    @PostMapping
    public Variante save(@PathVariable Long productoId, @Valid @RequestBody VarianteRequest request){
        return varianteService.crear(productoId, request);
    }

    //  Traer, mostrar: productos (VARIANTES).
    @GetMapping
    public List<Variante> findByProducto(@PathVariable Long productoId){
        return varianteService.listar(productoId);
    }

    // Modificar: productos (VARIANTES). Llama al metodo en service
    @PutMapping("/{id}")
    public Variante update(@PathVariable Long productoId,@PathVariable Long id, @Valid @RequestBody VarianteRequest request){
       return  varianteService.actualizar(productoId, id, request);
    }

    // Baja lógica: elimina un producto (VARIANTES). Llama al metodo en service
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long productoId, @PathVariable Long id){
       varianteService.eliminar(productoId, id);
    }
}
