package com.mx.Huespedes.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.mx.Huespedes.entity.Huesped;

public interface IHuespedesRepository extends JpaRepository<Huesped, Integer> {

    // Busca un huesped por email para verificar duplicados
    Optional<Huesped> findByEmail(String email);

    // Busca todos los huespedes activos (eliminacion logica)
    List<Huesped> findByActivoTrue();

}