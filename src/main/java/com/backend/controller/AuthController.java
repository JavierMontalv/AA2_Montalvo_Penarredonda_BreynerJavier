// src/main/java/controller/AuthController.java
package com.backend.controller;

import com.backend.dto.LoginRequest;
import com.backend.dto.LoginResponse;
import com.backend.dto.MensajeResponse;
import jakarta.validation.Valid;
import java.util.Optional;
import com.backend.model.Usuario;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import com.backend.service.UsuarioService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

  private final UsuarioService usuarioService;
  private final PasswordEncoder passwordEncoder;

  public AuthController(UsuarioService usuarioService, PasswordEncoder passwordEncoder) {
    this.usuarioService = usuarioService;
    this.passwordEncoder = passwordEncoder;
  }

  @PostMapping("/login")
  public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {
    Optional<Usuario> usuarioOpt = usuarioService.buscarPorUsernameOCorreo(request.getUsuarioOCorreo());

    if (usuarioOpt.isEmpty()) {
      return ResponseEntity.status(401).body(new MensajeResponse("Credenciales inválidas"));
    }

    Usuario usuario = usuarioOpt.get();

    if (!Boolean.TRUE.equals(usuario.getActivo())) {
      return ResponseEntity.status(403).body(new MensajeResponse("Usuario inactivo"));
    }

    if (!passwordEncoder.matches(request.getPassword(), usuario.getPassword())) {
      return ResponseEntity.status(401).body(new MensajeResponse("Credenciales inválidas"));
    }

    LoginResponse response = new LoginResponse(
      usuario.getId(),
      usuario.getNombre(),
      usuario.getUsername(),
      usuario.getCorreo(),
      usuario.getRol(),
      "Inicio de sesión exitoso"
    );

    return ResponseEntity.ok(response);
  }
}
