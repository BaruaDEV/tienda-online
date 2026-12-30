package dev.barua.tienda_online.service;

import dev.barua.tienda_online.dto.CategoriaRequest;
import dev.barua.tienda_online.entity.Categoria;
import dev.barua.tienda_online.repository.CategoriaRepository;
import dev.barua.tienda_online.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor

public class CategoriaService {
    private final CategoriaRepository categoriaRepository;
    private final ProductoRepository productoRepository;

    public List<Categoria> listar() { return categoriaRepository.findByEliminadoFalse(); }

    public Categoria buscarPorId(Long id) {
        return categoriaRepository.findByIdAndEliminadoFalse(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Categoria no encontrada"));
    }

    // Metodo: crear categoria. Lo manda al controller
    public Categoria crear(CategoriaRequest request) {
        if(categoriaRepository.existsByNombreIgnoreCaseAndEliminadoFalse(request.nombre())){
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Ya existe una Categoria con ese nombre");
        }
        Categoria categoria = Categoria.builder()
                .nombre(request.nombre())
                .descripcion(request.descripcion())
                .build();
        return categoriaRepository.save(categoria);
    }

    // Metodo: actualizar categoria. Lo manda al controller
    public Categoria actualizar(Long id, CategoriaRequest request){
        Categoria categoria = buscarPorId(id);

        if(categoriaRepository.existsByNombreIgnoreCaseAndEliminadoFalseAndIdNot(request.nombre(),id)){
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Ya existe una Categoria con ese nombre");
        }

        categoria.setNombre(request.nombre());
        categoria.setDescripcion(request.descripcion());
        return categoriaRepository.save(categoria);
    }
    // Metodo: eliminar categoria. Lo manda al controller
    public void eliminar(Long id){
        Categoria categoria = buscarPorId(id);
        if(productoRepository.existsByCategoriaIdAndEliminadoFalse(id)){
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "La categoria tiene productos");
        }
        categoria.setEliminado(true);
        categoriaRepository.save(categoria);
    }
}
