package com.mx.Habitaciones.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "MS_HABITACIONES")
@Data
public class Habitacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(unique = true)
    private int numero;
    @Enumerated(EnumType.STRING)
    private TipoHabitacion tipo;
    private Double precioPorNoche;
    private int capacidad;
    @Enumerated(EnumType.STRING)
    private EstadoHabitacion estado;
    private int piso;
    private String descripcion;

    // Se ejecuta automaticamente ANTES de guardar en la BD
    @PrePersist
    public void prePersist() {
        // Por defecto toda habitacion nueva esta disponible
        this.estado = EstadoHabitacion.DISPONIBLE;
    }

}