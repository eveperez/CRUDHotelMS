package com.mx.Reservaciones.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDate;

@Data
public class ReservacionRequestDTO {

    @NotNull(message = "El id del huesped es obligatorio")
    private Integer huespedId;
    @NotNull(message = "El id de la habitacion es obligatorio")
    private Integer habitacionId;
    @NotNull(message = "La fecha de inicio es obligatoria")
    @Future(message = "La fecha de inicio debe ser una fecha futura")
    private LocalDate fechaInicio;
    @NotNull(message = "La fecha de fin es obligatoria")
    @Future(message = "La fecha de fin debe ser una fecha futura")
    private LocalDate fechaFin;

}