// src/main/java/service/UsuarioService.java
package com.backend.service;

import java.util.List;
import java.util.Optional;
import com.backend.model.Usuario;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.backend.repository.UsuarioRepository;

@Service
public class UsuarioService {

  private final UsuarioRepository usuarioRepository;
  private final PasswordEncoder passwordEncoder;

  public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
    this.usuarioRepository = usuarioRepository;
    this.passwordEncoder = passwordEncoder;
  }

  public List<Usuario> listarTodos() {
    return usuarioRepository.findAll();
  }

  public Usuario obtenerPorId(Long id) {
    return usuarioRepository.findById(id)
      .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id: " + id));
  }

  public Optional<Usuario> buscarPorUsernameOCorreo(String valor) {
    return usuarioRepository.findByUsernameOrCorreo(valor, valor);
  }

  public Usuario crear(Usuario usuario) {
    if (usuarioRepository.existsByUsername(usuario.getUsername())) {
      throw new RuntimeException("El username ya está registrado");
    }

    if (usuarioRepository.existsByCorreo(usuario.getCorreo())) {
      throw new RuntimeException("El correo ya está registrado");
    }

    usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
    return usuarioRepository.save(usuario);
  }

  public Usuario actualizar(Long id, Usuario usuarioActualizado) {
    Usuario usuario = obtenerPorId(id);

    if (!usuario.getUsername().equals(usuarioActualizado.getUsername())
      && usuarioRepository.existsByUsername(usuarioActualizado.getUsername())) {
      throw new RuntimeException("El username ya está registrado");
    }

    if (!usuario.getCorreo().equals(usuarioActualizado.getCorreo())
      && usuarioRepository.existsByCorreo(usuarioActualizado.getCorreo())) {
      throw new RuntimeException("El correo ya está registrado");
    }

    usuario.setNombre(usuarioActualizado.getNombre());
    usuario.setUsername(usuarioActualizado.getUsername());
    usuario.setCorreo(usuarioActualizado.getCorreo());
    usuario.setRol(usuarioActualizado.getRol());
    usuario.setActivo(usuarioActualizado.getActivo());

    if (usuarioActualizado.getPassword() != null && !usuarioActualizado.getPassword().isBlank()) {
      usuario.setPassword(passwordEncoder.encode(usuarioActualizado.getPassword()));
    }

    return usuarioRepository.save(usuario);
  }

  public void eliminar(Long id) {
    Usuario usuario = obtenerPorId(id);
    usuarioRepository.delete(usuario);
  }
}
