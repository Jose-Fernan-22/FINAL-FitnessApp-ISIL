package com.init.RestFitnessApp.repository;

import com.init.RestFitnessApp.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    
    // Método para buscar por correo (útil para validaciones)
    Optional<Usuario> findByCorreo(String correo); 

    // Método específico para el LOGIN
    Optional<Usuario> findByCorreoAndContrasenha(String correo, String contrasenha); 

    // Para verificar duplicados rápidamente
    boolean existsByCorreo(String correo); 
}