// src/main/java/dto/LoginRequest.java
package com.backend.dto;

import jakarta.validation.constraints.NotBlank;

public class LoginRequest {

  @NotBlank(message = "El usuario o correo es obligatorio")
  private String usuarioOCorreo;

  @NotBlank(message = "La contraseña es obligatoria")
  private String password;

  public LoginRequest() {
  }

  public String getUsuarioOCorreo() {
    return usuarioOCorreo;
  }

  public void setUsuarioOCorreo(String usuarioOCorreo) {
    this.usuarioOCorreo = usuarioOCorreo;
  }

  public String getPassword() {
    return password;
  }

  public void setPassword(String password) {
    this.password = password;
  }
}
