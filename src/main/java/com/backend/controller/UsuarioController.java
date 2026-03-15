// src/main/java/controller/UsuarioController.java
package com.backend.controller;

import jakarta.validation.Valid;
import java.util.List;
import com.backend.model.Usuario;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.backend.service.UsuarioService;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

  private final UsuarioService usuarioService;

  public UsuarioController(UsuarioService usuarioService) {
    this.usuarioService = usuarioService;
  }

  @GetMapping
  public ResponseEntity<List<Usuario>> listar() {
    return ResponseEntity.ok(usuarioService.listarTodos());
  }

  @GetMapping("/{id}")
  public ResponseEntity<Usuario> obtenerPorId(@PathVariable Long id) {
    return ResponseEntity.ok(usuarioService.obtenerPorId(id));
  }

  @PostMapping
  public ResponseEntity<Usuario> crear(@Valid @RequestBody Usuario usuario) {
    return ResponseEntity.ok(usuarioService.crear(usuario));
  }

  @PutMapping("/{id}")
  public ResponseEntity<Usuario> actualizar(@PathVariable Long id, @Valid @RequestBody Usuario usuario) {
    return ResponseEntity.ok(usuarioService.actualizar(id, usuario));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<String> eliminar(@PathVariable Long id) {
    usuarioService.eliminar(id);
    return ResponseEntity.ok("Usuario eliminado correctamente");
  }
}
