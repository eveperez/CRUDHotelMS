package com.mx.Habitaciones.controller;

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
import com.mx.Habitaciones.dto.HabitacionRequestDTO;
import com.mx.Habitaciones.entity.EstadoHabitacion;
import com.mx.Habitaciones.service.HabitacionService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("habitaciones")
public class HabitacionController {

    // Inyeccion por constructor
    private final HabitacionService service;

    public HabitacionController(HabitacionService service) {
        this.service = service;
    }

    // Listar todas las habitaciones
    @GetMapping
    public ResponseEntity<?> listar() {
        return ResponseEntity.ok(service.listar());
    }

    // Listar habitaciones disponibles
    @GetMapping("/disponibles")
    public ResponseEntity<?> listarDisponibles() {
        return ResponseEntity.ok(service.listarPorEstado(EstadoHabitacion.DISPONIBLE));
    }

    // Listar habitaciones ocupadas
    @GetMapping("/ocupadas")
    public ResponseEntity<?> listarOcupadas() {
        return ResponseEntity.ok(service.listarPorEstado(EstadoHabitacion.OCUPADA));
    }

    // Listar habitaciones en mantenimiento
    @GetMapping("/mantenimiento")
    public ResponseEntity<?> listarEnMantenimiento() {
        return ResponseEntity.ok(service.listarPorEstado(EstadoHabitacion.MANTENIMIENTO));
    }

    // Guardar una habitacion
    @PostMapping
    public ResponseEntity<?> guardar(@Valid @RequestBody HabitacionRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(dto));
    }

    // Buscar habitacion por id
    @GetMapping("/{id}")
    public ResponseEntity<?> buscar(@PathVariable int id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    // Editar habitacion
    @PutMapping("/{id}")
    public ResponseEntity<?> editar(@PathVariable int id, @Valid @RequestBody HabitacionRequestDTO dto) {
        return ResponseEntity.ok(service.editar(id, dto));
    }

    // Eliminar habitacion
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    // ----ESTADOS----

    // DISPONIBLE a OCUPADA
    @PutMapping("/{id}/ocupar")
    public ResponseEntity<?> ocupar(@PathVariable int id) {
        return ResponseEntity.ok(service.ocupar(id));
    }

    // OCUPADA a DISPONIBLE
    @PutMapping("/{id}/liberar")
    public ResponseEntity<?> liberar(@PathVariable int id) {
        return ResponseEntity.ok(service.liberar(id));
    }

    // DISPONIBLE a MANTENIMIENTO
    @PutMapping("/{id}/mantenimiento")
    public ResponseEntity<?> ponerEnMantenimiento(@PathVariable int id) {
        return ResponseEntity.ok(service.ponerEnMantenimiento(id));
    }

    // MANTENIMIENTO a DISPONIBLE
    @PutMapping("/{id}/terminar-mantenimiento")
    public ResponseEntity<?> terminarMantenimiento(@PathVariable int id) {
        return ResponseEntity.ok(service.terminarMantenimiento(id));
    }

}