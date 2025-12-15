package com.init.RestFitnessApp.service;

import com.init.RestFitnessApp.dto.*;
import com.init.RestFitnessApp.entity.Usuario;
import com.init.RestFitnessApp.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    // --- MAPPERS MANUALES (DTO <-> Entidad) ---
    
    // Convierte de Entidad (BD) a DTO (Respuesta JSON limpia)
    private UsuarioResponseDTO mapToResponse(Usuario u) {
        UsuarioResponseDTO dto = new UsuarioResponseDTO();
        dto.setId(u.getIdUsuario());
        dto.setNombre(u.getNombre());
        dto.setApellidoPaterno(u.getApellidoPaterno());
        dto.setApellidoMaterno(u.getApellidoMaterno());
        dto.setCorreo(u.getCorreo());
        dto.setRol(u.getRol());
        dto.setEstado(u.getEstado());
        return dto; 
    }

    // Pasa los datos del DTO a la Entidad para guardar
    private void mapFromRequest(Usuario u, UsuarioRequestDTO dto) {
        u.setNombre(dto.getNombre());
        u.setApellidoPaterno(dto.getApellidoPaterno());
        u.setApellidoMaterno(dto.getApellidoMaterno());
        u.setCorreo(dto.getCorreo());
        u.setContrasenha(dto.getContrasenha());
        u.setRol(dto.getRol());
        
        // Si no envían estado, asumimos "Activo"
        if (dto.getEstado() != null && !dto.getEstado().isEmpty()) {
            u.setEstado(dto.getEstado());
        } else {
            u.setEstado("Activo");
        } 
    }

    // --- MÉTODOS DE NEGOCIO ---

    public List<UsuarioResponseDTO> listarUsuarios() {
        return usuarioRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public UsuarioResponseDTO obtenerPorId(Long id) {
        Usuario u = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        return mapToResponse(u);
    }

    public UsuarioResponseDTO crearUsuario(UsuarioRequestDTO dto) {
        // Validar que el correo no exista ya 
        if (usuarioRepository.existsByCorreo(dto.getCorreo())) {
            throw new RuntimeException("El correo ya existe");
        }
        Usuario u = new Usuario();
        mapFromRequest(u, dto);
        return mapToResponse(usuarioRepository.save(u));
    }

    public UsuarioResponseDTO actualizarUsuario(Long id, UsuarioRequestDTO dto) {
        Usuario u = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        
        // Validar si cambia el correo, que el nuevo no pertenezca a otro 
        if (!u.getCorreo().equals(dto.getCorreo()) && usuarioRepository.existsByCorreo(dto.getCorreo())) {
            throw new RuntimeException("El correo ya está en uso por otro usuario");
        }
        
        mapFromRequest(u, dto);
        return mapToResponse(usuarioRepository.save(u));
    }

    public void eliminarUsuario(Long id) {
        if (!usuarioRepository.existsById(id)) {
            throw new RuntimeException("Usuario no encontrado");
        }
        usuarioRepository.deleteById(id);
    }

    // Lógica de Login 
    public UsuarioResponseDTO validarLogin(LoginRequestDTO loginDTO) {
        Usuario u = usuarioRepository.findByCorreoAndContrasenha(loginDTO.getCorreo(), loginDTO.getContrasenha())
                .orElseThrow(() -> new RuntimeException("Credenciales incorrectas"));
        return mapToResponse(u);
    }
}