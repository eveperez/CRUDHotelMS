package com.mx.Reservaciones.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import feign.FeignException;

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

    // Cuando no se encuentra una reservacion
    @ExceptionHandler(RecursoNotFoundException.class)
    public ResponseEntity<Map<String, Object>> recursoNotFound(RecursoNotFoundException ex) {
        return buildResponse("Recurso no encontrado", ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    // Cuando se viola una regla de negocio
    @ExceptionHandler(ReglaNegocioException.class)
    public ResponseEntity<Map<String, Object>> reglaNegocio(ReglaNegocioException ex) {
        return buildResponse("Regla de negocio", ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    // Maneja errores 404 que vienen de peticiones Feign a otros microservicios
    @ExceptionHandler(FeignException.NotFound.class)
    public ResponseEntity<Map<String, Object>> feignNotFound(FeignException.NotFound ex) {
        return buildResponse("Recurso externo no encontrado", "El recurso solicitado no existe en el microservicio remoto", HttpStatus.NOT_FOUND);
    }

    // Maneja errores generales de Feign
    @ExceptionHandler(FeignException.class)
    public ResponseEntity<Map<String, Object>> feignException(FeignException ex) {
        return buildResponse("Error de comunicacion", "Error al comunicarse con otro microservicio", HttpStatus.SERVICE_UNAVAILABLE);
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

    // Maneja cualquier otro error no manejado
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> exceptionGeneral(Exception ex) {
        return buildResponse("Error interno del servidor", ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }

}