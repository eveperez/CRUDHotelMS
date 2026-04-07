package com.mx.Reservaciones.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.mx.Reservaciones.entity.EstatusReservacion;
import com.mx.Reservaciones.entity.Reservacion;

public interface IReservacionesRepository extends JpaRepository<Reservacion, Integer> {

    // Busca todas las reservaciones de un huesped especifico
    List<Reservacion> findByHuespedId(int huespedId);

    // Busca todas las reservaciones de una habitacion especifica
    List<Reservacion> findByHabitacionId(int habitacionId);

    // Busca todas las reservaciones por estatus
    List<Reservacion> findByEstatus(EstatusReservacion estatus);

    // Verifica si existe una reservacion activa para una habitacion
    boolean existsByHabitacionIdAndEstatusIn(int habitacionId, List<EstatusReservacion> estatuses);

}