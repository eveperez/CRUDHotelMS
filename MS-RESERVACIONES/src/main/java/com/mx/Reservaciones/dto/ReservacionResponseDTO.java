package com.mx.Reservaciones.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@JsonPropertyOrder({"id", "huespedId", "habitacionId", "fechaInicio", "fechaFin", "total", "estatus", "fechaCreacion"})
@Data
public class ReservacionResponseDTO {

    private int id;
    private int huespedId;
    private int habitacionId;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private Double total;
    private String estatus;
    private LocalDateTime fechaCreacion;

}