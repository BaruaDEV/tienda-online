package dev.barua.tienda_online.controller;

import dev.barua.tienda_online.dto.ProductoRequest;
import dev.barua.tienda_online.entity.Producto;
import dev.barua.tienda_online.service.ProductoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
@RequiredArgsConstructor

public class ProductoController {

    private final ProductoService productoService;

    // Crear Productos
    @PostMapping
    public Producto save(@Valid @RequestBody ProductoRequest request){
        return productoService.crear(request);
    }

    // Buscar y traer productos
    @GetMapping
    public List<Producto> findAll(){
        return productoService.listar();
    }

    @GetMapping("/{id}")
    public Producto findById(@PathVariable Long id){
        return productoService.buscarPorId(id);
    }

    // Baja lógica para eliminar producto
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id){
       productoService.eliminar(id);
    }

    // Actualizar Productos
    @PutMapping("/{id}")
    public Producto update(@PathVariable Long id, @Valid @RequestBody ProductoRequest request){
        return productoService.actualizar(id, request);
    }
}
