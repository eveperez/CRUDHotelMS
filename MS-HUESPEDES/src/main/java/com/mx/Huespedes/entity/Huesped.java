package com.mx.Huespedes.entity;

import java.time.LocalDateTime;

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
@Table(name = "MS_HUESPEDES")
@Data
public class Huesped {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nombre;

    @Column(unique = true)
    private String email;

    private String telefono;

    // Guarda INE o PASAPORTE
    @Enumerated(EnumType.STRING)
    private TipoIdentificacion tipoIdentificacion;
    private LocalDateTime fechaRegistro;

    // Eliminacion logica
    private boolean activo;

    // Se ejecuta automaticamente ANTES de guardar en la BD
    @PrePersist
    public void prePersist() {
        this.fechaRegistro = LocalDateTime.now();
        this.activo = true; // Por defecto el huesped se registra activo
    }

}
