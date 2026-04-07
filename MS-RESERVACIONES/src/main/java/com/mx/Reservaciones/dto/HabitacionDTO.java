package com.mx.Reservaciones.dto;

import lombok.Data;

// DTO que representa la respuesta del MS-HABITACIONES
@Data
public class HabitacionDTO {
    private int id;
    private int numero;
    private String tipo;
    private Double precioPorNoche;
    private int capacidad;
    private String estado;
}