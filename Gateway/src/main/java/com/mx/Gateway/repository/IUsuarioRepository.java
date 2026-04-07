package com.mx.Gateway.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.mx.Gateway.entity.Usuario;

public interface IUsuarioRepository extends JpaRepository<Usuario, Integer> {

    Optional<Usuario> findByUsername(String username);

}