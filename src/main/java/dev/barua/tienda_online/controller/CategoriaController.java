package dev.barua.tienda_online.controller;

import dev.barua.tienda_online.dto.CategoriaRequest;
import dev.barua.tienda_online.entity.Categoria;
import dev.barua.tienda_online.service.CategoriaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categorias")
@RequiredArgsConstructor

public class CategoriaController {

    private final CategoriaService categoriaService;

    // Crear categorias
    @PostMapping
    public Categoria save(@Valid @RequestBody CategoriaRequest request) {
        return categoriaService.crear(request);
    }

    // Traer/mostrar categorias
    @GetMapping
    public List<Categoria> findAll() {
        return categoriaService.listar();
    }

    @GetMapping("/{id}")
    public Categoria findById(@PathVariable Long id) { return categoriaService.buscarPorId(id); }

    // Baja lógica para eliminar categorias
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id){ categoriaService.eliminar(id); }

    // Actualizar categorias
    @PutMapping("/{id}")
    public Categoria update(@PathVariable Long id, @Valid @RequestBody CategoriaRequest request){
        return categoriaService.actualizar(id, request);
    }
}
