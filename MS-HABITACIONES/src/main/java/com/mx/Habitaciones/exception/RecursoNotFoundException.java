package com.mx.Habitaciones.exception;

// Cuando no se encuentra una habitacion
@SuppressWarnings("serial")
public class RecursoNotFoundException extends RuntimeException {
    public RecursoNotFoundException(String mensaje) {
        super(mensaje);
    }
}