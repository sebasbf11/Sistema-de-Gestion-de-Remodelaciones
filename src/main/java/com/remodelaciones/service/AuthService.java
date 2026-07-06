package com.remodelaciones.service;

import com.remodelaciones.domain.Usuario;
import com.remodelaciones.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordService passwordService;

    public AuthService(UsuarioRepository usuarioRepository, PasswordService passwordService) {
        this.usuarioRepository = usuarioRepository;
        this.passwordService = passwordService;
    }

    public Optional<Usuario> autenticar(String correo, String password) {
        return usuarioRepository.findByCorreoIgnoreCase(correo)
                .filter(usuario -> passwordService.matches(password, usuario.getPasswordHash()));
    }
}