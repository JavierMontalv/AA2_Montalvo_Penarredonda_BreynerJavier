// src/main/java/repository/UsuarioRepository.java
package com.backend.repository;

import java.util.Optional;
import com.backend.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

  Optional<Usuario> findByUsername(String username);

  Optional<Usuario> findByCorreo(String correo);

  Optional<Usuario> findByUsernameOrCorreo(String username, String correo);

  boolean existsByUsername(String username);

  boolean existsByCorreo(String correo);
}
