package com.mx.Huespedes.exception;

// Excepcion para cuando no se encuentra un recurso en la BD
@SuppressWarnings("serial")
public class RecursoNotFoundException extends RuntimeException {
    public RecursoNotFoundException(String mensaje) {
        super(mensaje);
    }
}