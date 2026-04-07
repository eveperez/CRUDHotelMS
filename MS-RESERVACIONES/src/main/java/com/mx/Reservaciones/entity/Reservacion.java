package com.mx.Reservaciones.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "MS_RESERVACIONES")
@Data
public class Reservacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private int huespedId;
    private int habitacionId;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private Double total;
    @Enumerated(EnumType.STRING)
    private EstatusReservacion estatus;
    private LocalDateTime fechaCreacion;

    // Se ejecuta automaticamente ANTES de guardar en la BD
    @PrePersist
    public void prePersist() {
        // Por defecto toda reservacion nueva esta PENDIENTE
        this.estatus = EstatusReservacion.PENDIENTE;
        this.fechaCreacion = LocalDateTime.now();
    }

}