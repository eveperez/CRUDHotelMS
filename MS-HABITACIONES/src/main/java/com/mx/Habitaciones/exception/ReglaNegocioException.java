package com.mx.Habitaciones.exception;

// Ejemplo, transicion de estado invalida
@SuppressWarnings("serial")
public class ReglaNegocioException extends RuntimeException {
    public ReglaNegocioException(String mensaje) {
        super(mensaje);
    }
}