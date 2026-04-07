package com.mx.Huespedes.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

@JsonPropertyOrder({"id", "nombre", "email", "telefono", "tipoIdentificacion", "fechaRegistro", "activo"})
@Data
public class HuespedResponseDTO {

    private int id;
    private String nombre;
    private String email;
    private String telefono;
    private String tipoIdentificacion;
    private String fechaRegistro;

    // Indica si el huesped esta activo o inactivo
    private boolean activo;

}