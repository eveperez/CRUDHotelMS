package com.mx.Habitaciones.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.mx.Habitaciones.entity.EstadoHabitacion;
import com.mx.Habitaciones.entity.Habitacion;

public interface IHabitacionesRepository extends JpaRepository<Habitacion, Integer> {

    Optional<Habitacion> findByNumero(int numero);

    List<Habitacion> findByEstado(EstadoHabitacion estado);

}