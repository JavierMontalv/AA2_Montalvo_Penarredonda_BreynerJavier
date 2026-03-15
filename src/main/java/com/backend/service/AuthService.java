// src/main/java/service/AuthService.java
package com.backend.service;

import java.util.ArrayList;
import com.backend.model.Usuario;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.backend.repository.UsuarioRepository;

@Service
public class AuthService implements UserDetailsService {

  private final UsuarioRepository usuarioRepository;

  public AuthService(UsuarioRepository usuarioRepository) {
    this.usuarioRepository = usuarioRepository;
  }

  @Override
  public UserDetails loadUserByUsername(String usernameOrEmail) throws UsernameNotFoundException {
    Usuario usuario = usuarioRepository
      .findByUsernameOrCorreo(usernameOrEmail, usernameOrEmail)
      .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));

    return new User(
      usuario.getUsername(),
      usuario.getPassword(),
      Boolean.TRUE.equals(usuario.getActivo()),
      true,
      true,
      true,
      new ArrayList<>()
    );
  }
}
