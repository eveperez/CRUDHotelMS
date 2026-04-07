package com.mx.Reservaciones.exception;

// Cuando no se encuentra un recurso
@SuppressWarnings("serial")
public class RecursoNotFoundException extends RuntimeException {
    public RecursoNotFoundException(String mensaje) {
        super(mensaje);
    }
}