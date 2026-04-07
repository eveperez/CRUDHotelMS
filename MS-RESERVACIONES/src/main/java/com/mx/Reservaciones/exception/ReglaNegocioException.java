package com.mx.Reservaciones.exception;

// Ejemplo, huesped inactivo, habitacion no disponible, fechas invalidas
@SuppressWarnings("serial")
public class ReglaNegocioException extends RuntimeException {
    public ReglaNegocioException(String mensaje) {
        super(mensaje);
    }
}