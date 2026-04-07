package com.mx.Huespedes.controller;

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
import com.mx.Huespedes.dto.HuespedRequestDTO;
import com.mx.Huespedes.service.HuespedService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("huespedes")
public class HuespedController {

    // Inyeccion por constructor
    private final HuespedService service;

    public HuespedController(HuespedService service) {
        this.service = service;
    }

    // Listar todos los huespedes
    @GetMapping
    public ResponseEntity<?> listar() {
        return ResponseEntity.ok(service.listar());
    }

    // Listar solo huespedes activos
    @GetMapping("/activos")
    public ResponseEntity<?> listarActivos() {
        return ResponseEntity.ok(service.listarActivos());
    }

    // Guardar un huesped
    @PostMapping
    public ResponseEntity<?> guardar(@Valid @RequestBody HuespedRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(dto));
    }

    // Buscar huesped por id
    @GetMapping("/{id}")
    public ResponseEntity<?> buscar(@PathVariable int id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    // Editar huesped
    @PutMapping("/{id}")
    public ResponseEntity<?> editar(@PathVariable int id, @Valid @RequestBody HuespedRequestDTO dto) {
        return ResponseEntity.ok(service.editar(id, dto));
    }

    // Eliminacion logica
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

}