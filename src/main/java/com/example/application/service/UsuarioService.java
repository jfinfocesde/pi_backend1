package com.example.application.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.application.model.Usuario;
import com.example.application.repository.UsuarioRepository;

@Service
public class UsuarioService {

    private final UsuarioRepository repo;

    public UsuarioService(UsuarioRepository repo) {
        this.repo = repo;
    }

    public List<Usuario> obtenerUsuarios() {
        return repo.findAll();
    }

    public Usuario guardarUsuario(Usuario usuario) {
        return repo.save(usuario);
    }

    // Métodos adicionales útiles
    public Optional<Usuario> findById(Long id) {
        return repo.findById(id);
    }

    public void deleteById(Long id) {
        repo.deleteById(id);
    }

    public Optional<Usuario> findByEmail(String email) {
        return Optional.ofNullable(repo.findByEmail(email));
    }

    public Usuario save(Usuario usuario) {
        return repo.save(usuario);
    }

    public List<Usuario> findAll() {
        return repo.findAll();
    }

    public Usuario authenticateUser(String email, String password) {
        Usuario user = repo.findByEmail(email);
        if (user == null) {
            throw new RuntimeException("Usuario no encontrado");
        }
        if (!password.equals(user.getPassword())) { // TODO: Add proper password hashing
            throw new RuntimeException("Contraseña incorrecta");
        }
        return user;
    }

    public Usuario registerUser(Usuario user) {
        if (repo.findByEmail(user.getEmail()) != null) {
            throw new RuntimeException("El email ya está registrado");
        }
        return save(user);
    }

    public boolean existsByEmail(String email) {
        return repo.findByEmail(email) != null;
    }
}