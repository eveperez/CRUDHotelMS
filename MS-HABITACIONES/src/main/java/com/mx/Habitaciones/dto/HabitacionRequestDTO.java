package com.mx.Habitaciones.dto;

import com.mx.Habitaciones.entity.TipoHabitacion;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class HabitacionRequestDTO {

    @NotNull(message = "El numero de habitacion es obligatorio")
    @Min(value = 1, message = "El numero de habitacion debe ser mayor a 0")
    private Integer numero;

    @NotNull(message = "El tipo de habitacion es obligatorio")
    private TipoHabitacion tipo;

    @NotNull(message = "El precio por noche es obligatorio")
    @Min(value = 0, message = "El precio no puede ser negativo")
    private Double precioPorNoche;

    @NotNull(message = "La capacidad es obligatoria")
    @Min(value = 1, message = "La capacidad debe ser minimo 1")
    private Integer capacidad;

    @NotNull(message = "El piso es obligatorio")
    @Min(value = 1, message = "El piso debe ser mayor a 0")
    private Integer piso;

    @NotBlank(message = "La descripcion es obligatoria")
    private String descripcion;

}