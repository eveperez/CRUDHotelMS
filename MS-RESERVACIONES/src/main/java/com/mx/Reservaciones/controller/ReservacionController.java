package com.mx.Reservaciones.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.mx.Reservaciones.dto.ReservacionRequestDTO;
import com.mx.Reservaciones.entity.EstatusReservacion;
import com.mx.Reservaciones.service.ReservacionService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("reservaciones")
public class ReservacionController {

    // Inyeccion por constructor
    private final ReservacionService service;

    public ReservacionController(ReservacionService service) {
        this.service = service;
    }

    // Listar todas las reservaciones
    @GetMapping
    public ResponseEntity<?> listar() {
        return ResponseEntity.ok(service.listar());
    }

    // Listar reservaciones por huesped
    @GetMapping("/huesped/{huespedId}")
    public ResponseEntity<?> listarPorHuesped(@PathVariable int huespedId) {
        return ResponseEntity.ok(service.listarPorHuesped(huespedId));
    }

    // Listar reservaciones por estatus
    @GetMapping("/estatus/{estatus}")
    public ResponseEntity<?> listarPorEstatus(@PathVariable EstatusReservacion estatus) {
        return ResponseEntity.ok(service.listarPorEstatus(estatus));
    }

    // Crear una nueva reservacion
    @PostMapping
    public ResponseEntity<?> crear(@Valid @RequestBody ReservacionRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(dto));
    }

    // Buscar reservacion por id
    @GetMapping("/{id}")
    public ResponseEntity<?> buscar(@PathVariable int id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    // ----ESTADOS----

    // PENDIENTE a CONFIRMADA
    @PutMapping("/{id}/confirmar")
    public ResponseEntity<?> confirmar(@PathVariable int id) {
        return ResponseEntity.ok(service.confirmar(id));
    }

    // CONFIRMADA a EN_CURSO
    @PutMapping("/{id}/iniciar")
    public ResponseEntity<?> iniciar(@PathVariable int id) {
        return ResponseEntity.ok(service.iniciar(id));
    }

    // EN_CURSO a FINALIZADA
    @PutMapping("/{id}/finalizar")
    public ResponseEntity<?> finalizar(@PathVariable int id) {
        return ResponseEntity.ok(service.finalizar(id));
    }

    // PENDIENTE / CONFIRMADA a CANCELADA
    @PutMapping("/{id}/cancelar")
    public ResponseEntity<?> cancelar(@PathVariable int id) {
        return ResponseEntity.ok(service.cancelar(id));
    }

    // Eliminar reservacion
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

}