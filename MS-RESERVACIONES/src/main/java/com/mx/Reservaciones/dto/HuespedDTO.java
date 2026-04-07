package com.mx.Reservaciones.dto;

import lombok.Data;

// DTO que representa la respuesta del MS-HUESPEDES
@Data
public class HuespedDTO {
    private int id;
    private String nombre;
    private String email;
    private boolean activo;
}