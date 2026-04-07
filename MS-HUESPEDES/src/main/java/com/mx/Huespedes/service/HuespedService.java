package com.mx.Huespedes.service;

import java.util.List;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import com.mx.Huespedes.dto.HuespedRequestDTO;
import com.mx.Huespedes.dto.HuespedResponseDTO;
import com.mx.Huespedes.entity.Huesped;
import com.mx.Huespedes.exception.RecursoNotFoundException;
import com.mx.Huespedes.exception.ReglaNegocioException;
import com.mx.Huespedes.repository.IHuespedesRepository;

@Service
public class HuespedService {

    // Inyeccion por constructor
    private final IHuespedesRepository repository;
    private final ModelMapper mapper;

    public HuespedService(IHuespedesRepository repository, ModelMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    // Listar todos los huespedes
    public List<HuespedResponseDTO> listar() {
        return repository.findAll()
                .stream()
                .map(h -> mapper.map(h, HuespedResponseDTO.class))
                .toList();
    }

    // Listar solo huespedes activos
    public List<HuespedResponseDTO> listarActivos() {
        return repository.findByActivoTrue()
                .stream()
                .map(h -> mapper.map(h, HuespedResponseDTO.class))
                .toList();
    }

    // Guardar un huesped
    public HuespedResponseDTO guardar(HuespedRequestDTO dto) {
        // Verifica que el email no este duplicado
        repository.findByEmail(dto.getEmail()).ifPresent(h -> {
            throw new ReglaNegocioException("El email ya esta registrado: " + dto.getEmail());
        });
        Huesped huesped = mapper.map(dto, Huesped.class);
        return mapper.map(repository.save(huesped), HuespedResponseDTO.class);
    }

    // Buscar huesped por id
    public HuespedResponseDTO buscarPorId(int id) {
        Huesped huesped = repository.findById(id)
                .orElseThrow(() -> new RecursoNotFoundException("Huesped no encontrado con el id: " + id));
        return mapper.map(huesped, HuespedResponseDTO.class);
    }

    // Editar huesped
    public HuespedResponseDTO editar(int id, HuespedRequestDTO dto) {
        Huesped huesped = repository.findById(id)
                .orElseThrow(() -> new RecursoNotFoundException("Huesped no encontrado con el id: " + id));
        // Actualiza los campos usando ModelMapper directamente sobre el objeto existente
        mapper.map(dto, huesped);
        return mapper.map(repository.save(huesped), HuespedResponseDTO.class);
    }

    // Eliminacion logica
    public void eliminar(int id) {
        Huesped huesped = repository.findById(id)
                .orElseThrow(() -> new RecursoNotFoundException("Huesped no encontrado con el id: " + id));

        huesped.setActivo(false);
        repository.save(huesped);
    }

    // Metodo para verificar si un huesped existe y esta activo
    // Lo usara MS-RESERVACIONES via RestTemplate
    public Huesped obtenerEntidad(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNotFoundException("Huesped no encontrado con el id: " + id));
    }

}