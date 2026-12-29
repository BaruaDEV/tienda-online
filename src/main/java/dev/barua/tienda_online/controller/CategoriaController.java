package dev.barua.tienda_online.controller;

import dev.barua.tienda_online.dto.CategoriaRequest;
import dev.barua.tienda_online.entity.Categoria;
import dev.barua.tienda_online.repository.CategoriaRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categorias")
@RequiredArgsConstructor

public class CategoriaController {

    private final CategoriaRepository categoriaRepository;

    @PostMapping
    public Categoria save(@Valid @RequestBody CategoriaRequest request)
    {
        Categoria categoria = Categoria.builder()
                .nombre(request.nombre())
                .descripcion(request.descripcion())
                .build();
        return categoriaRepository.save(categoria);
    }

    @GetMapping
    public List<Categoria> findAll() {
        return categoriaRepository.findAll();
    }
}
