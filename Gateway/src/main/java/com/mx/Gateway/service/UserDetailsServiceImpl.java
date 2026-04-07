package com.mx.Gateway.service;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.mx.Gateway.entity.Usuario;
import com.mx.Gateway.repository.IUsuarioRepository;

// Implementacion de UserDetailsService para cargar usuarios desde la BD
@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final IUsuarioRepository repository;

    public UserDetailsServiceImpl(IUsuarioRepository repository) {
        this.repository = repository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Busca el usuario en la BD
        Usuario usuario = repository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));

        // Construye el UserDetails que Spring Security necesita
        return User.builder()
                .username(usuario.getUsername())
                .password(usuario.getPassword())
                // Quita el prefijo ROLE_ porque Spring lo agrega automaticamente
                .roles(usuario.getRol().name().replace("ROLE_", ""))
                .build();
    }

}