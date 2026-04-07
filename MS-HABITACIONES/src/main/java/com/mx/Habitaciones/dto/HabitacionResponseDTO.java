package com.mx.Habitaciones.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

@JsonPropertyOrder({"id", "numero", "tipo", "precioPorNoche", "capacidad", "estado", "piso", "descripcion"})
@Data
public class HabitacionResponseDTO {

    private int id;
    private int numero;
    private String tipo;
    private Double precioPorNoche;
    private int capacidad;
    private String estado;
    private int piso;
    private String descripcion;

}