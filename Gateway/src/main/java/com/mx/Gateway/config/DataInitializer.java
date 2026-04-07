package com.mx.Gateway.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.mx.Gateway.entity.Rol;
import com.mx.Gateway.entity.Usuario;
import com.mx.Gateway.repository.IUsuarioRepository;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(IUsuarioRepository repository, PasswordEncoder passwordEncoder) {
        return args -> {
            // Solo crea los usuarios si no existen
            if (repository.count() == 0) {

                // Crea usuario ADMIN
                Usuario admin = new Usuario();
                admin.setUsername("admin");
                // Encripta la contraseña con BCrypt
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setRol(Rol.ROLE_ADMIN);
                repository.save(admin);

                // Crea usuario USER
                Usuario user = new Usuario();
                user.setUsername("user");
                user.setPassword(passwordEncoder.encode("user123"));
                user.setRol(Rol.ROLE_USER);
                repository.save(user);

                System.out.println("Usuarios inicializados correctamente");
            }
        };
    }

}