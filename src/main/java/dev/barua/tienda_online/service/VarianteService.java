package dev.barua.tienda_online.service;

import dev.barua.tienda_online.dto.VarianteRequest;
import dev.barua.tienda_online.entity.Producto;
import dev.barua.tienda_online.entity.Variante;
import dev.barua.tienda_online.repository.VarianteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor

public class VarianteService {

    private final VarianteRepository varianteRepository;
    private final ProductoService productoService;

    public List<Variante> listar(Long productoId) {
        productoService.buscarPorId(productoId);
        return varianteRepository.findByProductoIdAndEliminadoFalse(productoId);
    }

    private Variante buscarVariante(Long productoId, Long id){
        return varianteRepository.findByIdAndProductoIdAndEliminadoFalse(id , productoId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Variante no encontrada"));
    }

    // Metodo crear variante, lo pasa a controller
    public Variante crear(Long productoId, VarianteRequest request) {
        Producto producto = productoService.buscarPorId(productoId);
        Variante variante = Variante.builder()
                .nombre(request.nombre())
                .precio(request.precio())
                .stock(request.stock())
                .producto(producto)
                .build();
        return varianteRepository.save(variante);
    }

    // Metodo actualizar variante, lo pasa a controller
    public Variante actualizar(Long productoId, Long id, VarianteRequest request){
        Variante variante = buscarVariante(productoId, id);
        variante.setNombre(request.nombre());
        variante.setPrecio(request.precio());
        variante.setStock(request.stock());
        return varianteRepository.save(variante);
    }

    // Metodo eliminar variante, lo pasa a controller
    public void eliminar(Long productoId, Long id){
        Variante variante = buscarVariante(productoId, id);
        variante.setEliminado(true);
        varianteRepository.save(variante);
    }
}
