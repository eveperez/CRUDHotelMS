package com.mx.Habitaciones.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Metodo para construir la respuesta de error
    private ResponseEntity<Map<String, Object>> buildResponse(String error, String mensaje, HttpStatus status) {
        Map<String, Object> response = new HashMap<>();
        response.put("timestamp", LocalDateTime.now());
        response.put("status", status.value());
        response.put("error", error);
        response.put("message", mensaje);
        return ResponseEntity.status(status).body(response);
    }

    // Cuando no se encuentra una habitacion
    @ExceptionHandler(RecursoNotFoundException.class)
    public ResponseEntity<Map<String, Object>> recursoNotFound(RecursoNotFoundException ex) {
        return buildResponse("Recurso no encontrado", ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    // Ejemplo, intentar cambiar estado de OCUPADA a MANTENIMIENTO
    @ExceptionHandler(ReglaNegocioException.class)
    public ResponseEntity<Map<String, Object>> reglaNegocio(ReglaNegocioException ex) {
        return buildResponse("Regla de negocio", ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    // Maneja errores de validacion del DTO
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> validacion(MethodArgumentNotValidException ex) {
        Map<String, String> errores = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
            errores.put(error.getField(), error.getDefaultMessage())
        );
        Map<String, Object> response = new HashMap<>();
        response.put("timestamp", LocalDateTime.now());
        response.put("status", HttpStatus.BAD_REQUEST.value());
        response.put("error", "Error de validacion");
        response.put("details", errores);
        return ResponseEntity.badRequest().body(response);
    }

    // Cualquier otro error no manejado
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> exceptionGeneral(Exception ex) {
        return buildResponse("Error interno del servidor", ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }

}