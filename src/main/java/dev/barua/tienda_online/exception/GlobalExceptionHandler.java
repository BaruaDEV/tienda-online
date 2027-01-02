package dev.barua.tienda_online.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;
import dev.barua.tienda_online.dto.ErrorResponse;

import java.util.HashMap;
import java.util.Map;
@RestControllerAdvice
public class GlobalExceptionHandler {
    //404 y 409 que lanzan los services
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ErrorResponse> manejarEstado(ResponseStatusException ex) {
        ErrorResponse error = new ErrorResponse(
                ex.getStatusCode().value(), ex.getReason(), Map.of());
        return ResponseEntity.status(ex.getStatusCode()).body(error);
        }

    // 400 de las validaciones de los DTO
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> manejarValidacion(MethodArgumentNotValidException ex) {
        Map<String, String> campos = new HashMap<>();
        for (FieldError campo : ex.getBindingResult().getFieldErrors()) {
            campos.put(campo.getField(), campo.getDefaultMessage());
        }
        ErrorResponse error = new ErrorResponse(400, "Hay datos invalidos", campos);
        return ResponseEntity.badRequest().body(error);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> manejarJson(HttpMessageNotReadableException ex) {
        ErrorResponse error = new ErrorResponse(
                400, "El JSON está mal escrito o tiene un valor inválido", Map.of());
        return ResponseEntity.badRequest().body(error);
    }
}
