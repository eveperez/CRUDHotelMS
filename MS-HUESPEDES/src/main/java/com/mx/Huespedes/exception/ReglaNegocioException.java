package com.mx.Huespedes.exception;

// Excepcion para cuando se viola una regla de negocio
@SuppressWarnings("serial")
public class ReglaNegocioException extends RuntimeException {
    public ReglaNegocioException(String mensaje) {
        super(mensaje);
    }
}