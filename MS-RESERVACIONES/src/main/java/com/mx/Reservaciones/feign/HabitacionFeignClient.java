package com.mx.Reservaciones.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import com.mx.Reservaciones.dto.HabitacionDTO;

// Cliente Feign para comunicarse con MS-HABITACIONES
@FeignClient(name = "MS-HABITACIONES", url = "http://localhost:8082/habitaciones")
public interface HabitacionFeignClient {

    // Obtiene la informacion de una habitacion por id
    @GetMapping("/{id}")
    HabitacionDTO obtenerHabitacion(@PathVariable int id);

    // Cambia el estado de la habitacion a OCUPADA
    // Se llama cuando se confirma una reservacion
    @PutMapping("/{id}/ocupar")
    HabitacionDTO ocuparHabitacion(@PathVariable int id);

    // Cambia el estado de la habitacion a DISPONIBLE
    // Se llama cuando se cancela o finaliza una reservacion
    @PutMapping("/{id}/liberar")
    HabitacionDTO liberarHabitacion(@PathVariable int id);

}