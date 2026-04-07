package com.mx.Huespedes.dto;

import com.mx.Huespedes.entity.TipoIdentificacion;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class HuespedRequestDTO {

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @NotBlank(message = "El email es obligatorio")
    @Email(message = "El email no es valido")
    private String email;

    @NotBlank(message = "El telefono es obligatorio")
    private String telefono;

    // NotNull porque es un enum, no un String
    @NotNull(message = "El tipo de identificacion es obligatorio")
    private TipoIdentificacion tipoIdentificacion;

}