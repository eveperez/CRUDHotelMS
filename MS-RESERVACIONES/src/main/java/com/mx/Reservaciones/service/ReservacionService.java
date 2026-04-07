package com.mx.Reservaciones.service;

import java.time.temporal.ChronoUnit;
import java.util.List;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.mx.Reservaciones.dto.HabitacionDTO;
import com.mx.Reservaciones.dto.HuespedDTO;
import com.mx.Reservaciones.dto.ReservacionRequestDTO;
import com.mx.Reservaciones.dto.ReservacionResponseDTO;
import com.mx.Reservaciones.entity.EstatusReservacion;
import com.mx.Reservaciones.entity.Reservacion;
import com.mx.Reservaciones.exception.RecursoNotFoundException;
import com.mx.Reservaciones.exception.ReglaNegocioException;
import com.mx.Reservaciones.feign.HabitacionFeignClient;
import com.mx.Reservaciones.repository.IReservacionesRepository;

@Service
public class ReservacionService {

    // Inyeccion por constructor
    private final IReservacionesRepository repository;
    private final RestTemplate restTemplate;
    private final ModelMapper mapper;
    private final HabitacionFeignClient habitacionClient;

    private final String URL_HUESPEDES = "http://localhost:8081/huespedes/";

    public ReservacionService(IReservacionesRepository repository, RestTemplate restTemplate,
            ModelMapper mapper, HabitacionFeignClient habitacionClient) {
        this.repository = repository;
        this.restTemplate = restTemplate;
        this.mapper = mapper;
        this.habitacionClient = habitacionClient;
    }

    // Listar todas las reservaciones
    public List<ReservacionResponseDTO> listar() {
        return repository.findAll()
                .stream()
                .map(r -> mapper.map(r, ReservacionResponseDTO.class))
                .toList();
    }

    // Listar reservaciones por huesped
    public List<ReservacionResponseDTO> listarPorHuesped(int huespedId) {
        return repository.findByHuespedId(huespedId)
                .stream()
                .map(r -> mapper.map(r, ReservacionResponseDTO.class))
                .toList();
    }

    // Listar reservaciones por estatus
    public List<ReservacionResponseDTO> listarPorEstatus(EstatusReservacion estatus) {
        return repository.findByEstatus(estatus)
                .stream()
                .map(r -> mapper.map(r, ReservacionResponseDTO.class))
                .toList();
    }

    // Crear una nueva reservacion
    public ReservacionResponseDTO crear(ReservacionRequestDTO dto) {

        if (!dto.getFechaFin().isAfter(dto.getFechaInicio())) {
            throw new ReglaNegocioException("La fecha de fin debe ser posterior a la fecha de inicio");
        }

        // Verifica que el huesped existe y esta activo
        HuespedDTO huesped;
        try {
            huesped = restTemplate.getForObject(URL_HUESPEDES + dto.getHuespedId(), HuespedDTO.class);
        } catch (Exception e) {
            throw new RecursoNotFoundException("No se pudo obtener la informacion del huesped con id: " + dto.getHuespedId());
        }

        if (huesped == null) {
            throw new RecursoNotFoundException("El huesped no existe con id: " + dto.getHuespedId());
        }

        if (!huesped.isActivo()) {
            throw new ReglaNegocioException("El huesped esta INACTIVO y no puede hacer reservaciones");
        }

        // Verifica que la habitacion existe y esta disponible via Feign
        HabitacionDTO habitacion = habitacionClient.obtenerHabitacion(dto.getHabitacionId());

        if (!"DISPONIBLE".equals(habitacion.getEstado())) {
            throw new ReglaNegocioException("La habitacion no esta DISPONIBLE. Estado actual: " + habitacion.getEstado());
        }

        // Verifica que no haya reservaciones activas para esa habitacion
        boolean tieneReservacionActiva = repository.existsByHabitacionIdAndEstatusIn(
                dto.getHabitacionId(),
                List.of(EstatusReservacion.PENDIENTE, EstatusReservacion.CONFIRMADA, EstatusReservacion.EN_CURSO)
        );

        if (tieneReservacionActiva) {
            throw new ReglaNegocioException("La habitacion ya tiene una reservacion activa");
        }

        // Calcula el total, precio por noche * numero de dias
        long dias = ChronoUnit.DAYS.between(dto.getFechaInicio(), dto.getFechaFin());
        double total = habitacion.getPrecioPorNoche() * dias;

        // Crea la reservacion
        Reservacion reservacion = mapper.map(dto, Reservacion.class);
        reservacion.setTotal(total);

        return mapper.map(repository.save(reservacion), ReservacionResponseDTO.class);
    }

    // Buscar reservacion por id
    public ReservacionResponseDTO buscarPorId(int id) {
        Reservacion reservacion = repository.findById(id)
                .orElseThrow(() -> new RecursoNotFoundException("Reservacion no encontrada con el id: " + id));
        return mapper.map(reservacion, ReservacionResponseDTO.class);
    }

    // ----ESTADOS----

    // PENDIENTE a CONFIRMADA
    public ReservacionResponseDTO confirmar(int id) {
        Reservacion reservacion = repository.findById(id)
                .orElseThrow(() -> new RecursoNotFoundException("Reservacion no encontrada con el id: " + id));

        // Solo reservaciones PENDIENTES pueden confirmarse
        if (reservacion.getEstatus() != EstatusReservacion.PENDIENTE) {
            throw new ReglaNegocioException("Solo reservaciones PENDIENTES pueden confirmarse. Estatus actual: " + reservacion.getEstatus());
        }

        // Ocupa la habitacion via Feign al confirmar
        habitacionClient.ocuparHabitacion(reservacion.getHabitacionId());

        reservacion.setEstatus(EstatusReservacion.CONFIRMADA);
        return mapper.map(repository.save(reservacion), ReservacionResponseDTO.class);
    }

    // CONFIRMADA a EN_CURSO
    public ReservacionResponseDTO iniciar(int id) {
        Reservacion reservacion = repository.findById(id)
                .orElseThrow(() -> new RecursoNotFoundException("Reservacion no encontrada con el id: " + id));

        // Solo reservaciones CONFIRMADAS pueden iniciarse
        if (reservacion.getEstatus() != EstatusReservacion.CONFIRMADA) {
            throw new ReglaNegocioException("Solo reservaciones CONFIRMADAS pueden iniciarse. Estatus actual: " + reservacion.getEstatus());
        }

        reservacion.setEstatus(EstatusReservacion.EN_CURSO);
        return mapper.map(repository.save(reservacion), ReservacionResponseDTO.class);
    }

    // EN_CURSO a FINALIZADA
    public ReservacionResponseDTO finalizar(int id) {
        Reservacion reservacion = repository.findById(id)
                .orElseThrow(() -> new RecursoNotFoundException("Reservacion no encontrada con el id: " + id));

        // Solo reservaciones EN_CURSO pueden finalizarse
        if (reservacion.getEstatus() != EstatusReservacion.EN_CURSO) {
            throw new ReglaNegocioException("Solo reservaciones EN_CURSO pueden finalizarse. Estatus actual: " + reservacion.getEstatus());
        }

        // Libera la habitacion via Feign al finalizar
        habitacionClient.liberarHabitacion(reservacion.getHabitacionId());

        reservacion.setEstatus(EstatusReservacion.FINALIZADA);
        return mapper.map(repository.save(reservacion), ReservacionResponseDTO.class);
    }

    // PENDIENTE / CONFIRMADA a CANCELADA
    public ReservacionResponseDTO cancelar(int id) {
        Reservacion reservacion = repository.findById(id)
                .orElseThrow(() -> new RecursoNotFoundException("Reservacion no encontrada con el id: " + id));

        // Solo reservaciones PENDIENTES o CONFIRMADAS pueden cancelarse
        if (reservacion.getEstatus() == EstatusReservacion.EN_CURSO) {
            throw new ReglaNegocioException("No se puede cancelar una reservacion EN_CURSO");
        }
        if (reservacion.getEstatus() == EstatusReservacion.FINALIZADA) {
            throw new ReglaNegocioException("No se puede cancelar una reservacion FINALIZADA");
        }
        if (reservacion.getEstatus() == EstatusReservacion.CANCELADA) {
            throw new ReglaNegocioException("La reservacion ya esta CANCELADA");
        }

        // Si estaba CONFIRMADA libera la habitacion via Feign
        if (reservacion.getEstatus() == EstatusReservacion.CONFIRMADA) {
            habitacionClient.liberarHabitacion(reservacion.getHabitacionId());
        }

        reservacion.setEstatus(EstatusReservacion.CANCELADA);
        return mapper.map(repository.save(reservacion), ReservacionResponseDTO.class);
    }

    // Eliminar reservacion
    public void eliminar(int id) {
        Reservacion reservacion = repository.findById(id)
                .orElseThrow(() -> new RecursoNotFoundException("Reservacion no encontrada con el id: " + id));
        repository.delete(reservacion);
    }

}