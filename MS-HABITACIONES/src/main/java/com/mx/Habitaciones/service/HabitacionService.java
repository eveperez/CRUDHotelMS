package com.mx.Habitaciones.service;

import java.util.List;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import com.mx.Habitaciones.dto.HabitacionRequestDTO;
import com.mx.Habitaciones.dto.HabitacionResponseDTO;
import com.mx.Habitaciones.entity.EstadoHabitacion;
import com.mx.Habitaciones.entity.Habitacion;
import com.mx.Habitaciones.exception.RecursoNotFoundException;
import com.mx.Habitaciones.exception.ReglaNegocioException;
import com.mx.Habitaciones.repository.IHabitacionesRepository;

@Service
public class HabitacionService {

    // Inyeccion por constructor
    private final IHabitacionesRepository repository;
    private final ModelMapper mapper;

    public HabitacionService(IHabitacionesRepository repository, ModelMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    // Listar todas las habitaciones
    public List<HabitacionResponseDTO> listar() {
        return repository.findAll()
                .stream()
                .map(h -> mapper.map(h, HabitacionResponseDTO.class))
                .toList();
    }

    // Listar habitaciones por estado
    public List<HabitacionResponseDTO> listarPorEstado(EstadoHabitacion estado) {
        return repository.findByEstado(estado)
                .stream()
                .map(h -> mapper.map(h, HabitacionResponseDTO.class))
                .toList();
    }

    // Guardar una habitacion
    public HabitacionResponseDTO guardar(HabitacionRequestDTO dto) {
        repository.findByNumero(dto.getNumero()).ifPresent(h -> {
            throw new ReglaNegocioException("Ya existe una habitacion con el numero: " + dto.getNumero());
        });
        Habitacion habitacion = mapper.map(dto, Habitacion.class);
        return mapper.map(repository.save(habitacion), HabitacionResponseDTO.class);
    }

    // Buscar habitacion por id
    public HabitacionResponseDTO buscarPorId(int id) {
        Habitacion habitacion = repository.findById(id)
                .orElseThrow(() -> new RecursoNotFoundException("Habitacion no encontrada con el id: " + id));
        return mapper.map(habitacion, HabitacionResponseDTO.class);
    }

    // Editar habitacion
    public HabitacionResponseDTO editar(int id, HabitacionRequestDTO dto) {
        Habitacion habitacion = repository.findById(id)
                .orElseThrow(() -> new RecursoNotFoundException("Habitacion no encontrada con el id: " + id));
        mapper.map(dto, habitacion);
        return mapper.map(repository.save(habitacion), HabitacionResponseDTO.class);
    }

    // Eliminar habitacion
    public void eliminar(int id) {
        Habitacion habitacion = repository.findById(id)
                .orElseThrow(() -> new RecursoNotFoundException("Habitacion no encontrada con el id: " + id));
        repository.delete(habitacion);
    }

    // ----ESTADOS----

    // DISPONIBLE a OCUPADA
    public HabitacionResponseDTO ocupar(int id) {
        Habitacion habitacion = repository.findById(id)
                .orElseThrow(() -> new RecursoNotFoundException("Habitacion no encontrada con el id: " + id));

        // Solo habitaciones DISPONIBLES pueden ocuparse
        if (habitacion.getEstado() != EstadoHabitacion.DISPONIBLE) {
            throw new ReglaNegocioException("Solo habitaciones DISPONIBLES pueden ocuparse. Estado actual: " + habitacion.getEstado());
        }

        habitacion.setEstado(EstadoHabitacion.OCUPADA);
        return mapper.map(repository.save(habitacion), HabitacionResponseDTO.class);
    }

    // OCUPADA a DISPONIBLE
    public HabitacionResponseDTO liberar(int id) {
        Habitacion habitacion = repository.findById(id)
                .orElseThrow(() -> new RecursoNotFoundException("Habitacion no encontrada con el id: " + id));

        // Solo habitaciones OCUPADAS pueden liberarse
        if (habitacion.getEstado() != EstadoHabitacion.OCUPADA) {
            throw new ReglaNegocioException("Solo habitaciones OCUPADAS pueden liberarse. Estado actual: " + habitacion.getEstado());
        }

        habitacion.setEstado(EstadoHabitacion.DISPONIBLE);
        return mapper.map(repository.save(habitacion), HabitacionResponseDTO.class);
    }

    // DISPONIBLE a MANTENIMIENTO
    public HabitacionResponseDTO ponerEnMantenimiento(int id) {
        Habitacion habitacion = repository.findById(id)
                .orElseThrow(() -> new RecursoNotFoundException("Habitacion no encontrada con el id: " + id));

        // Solo habitaciones DISPONIBLES pueden ponerse en mantenimiento
        if (habitacion.getEstado() != EstadoHabitacion.DISPONIBLE) {
            throw new ReglaNegocioException("Solo habitaciones DISPONIBLES pueden ponerse en mantenimiento. Estado actual: " + habitacion.getEstado());
        }

        habitacion.setEstado(EstadoHabitacion.MANTENIMIENTO);
        return mapper.map(repository.save(habitacion), HabitacionResponseDTO.class);
    }

    // MANTENIMIENTO a DISPONIBLE
    public HabitacionResponseDTO terminarMantenimiento(int id) {
        Habitacion habitacion = repository.findById(id)
                .orElseThrow(() -> new RecursoNotFoundException("Habitacion no encontrada con el id: " + id));

        // Solo habitaciones en MANTENIMIENTO pueden volver a DISPONIBLE
        if (habitacion.getEstado() != EstadoHabitacion.MANTENIMIENTO) {
            throw new ReglaNegocioException("Solo habitaciones en MANTENIMIENTO pueden terminar mantenimiento. Estado actual: " + habitacion.getEstado());
        }

        habitacion.setEstado(EstadoHabitacion.DISPONIBLE);
        return mapper.map(repository.save(habitacion), HabitacionResponseDTO.class);
    }

    // Metodo interno para verificar si una habitacion existe y esta disponible
    // Lo usara MS-RESERVACIONES via Feign
    public Habitacion obtenerEntidad(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNotFoundException("Habitacion no encontrada con el id: " + id));
    }

}