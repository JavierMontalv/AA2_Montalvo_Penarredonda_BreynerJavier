// src/main/java/dto/LoginResponse.java
package com.backend.dto;

public class LoginResponse {

  private Long id;
  private String nombre;
  private String username;
  private String correo;
  private String rol;
  private String mensaje;

  public LoginResponse() {
  }

  public LoginResponse(Long id, String nombre, String username, String correo, String rol, String mensaje) {
    this.id = id;
    this.nombre = nombre;
    this.username = username;
    this.correo = correo;
    this.rol = rol;
    this.mensaje = mensaje;
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getNombre() {
    return nombre;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

  public String getUsername() {
    return username;
  }

  public void setUsername(String username) {
    this.username = username;
  }

  public String getCorreo() {
    return correo;
  }

  public void setCorreo(String correo) {
    this.correo = correo;
  }

  public String getRol() {
    return rol;
  }

  public void setRol(String rol) {
    this.rol = rol;
  }

  public String getMensaje() {
    return mensaje;
  }

  public void setMensaje(String mensaje) {
    this.mensaje = mensaje;
  }
}
