// src/main/java/controller/CategoriaController.java
package com.backend.controller;

import jakarta.validation.Valid;
import java.util.List;
import com.backend.model.Categoria;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.backend.service.CategoriaService;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {

  private final CategoriaService categoriaService;

  public CategoriaController(CategoriaService categoriaService) {
    this.categoriaService = categoriaService;
  }

  @GetMapping
  public ResponseEntity<List<Categoria>> listar() {
    return ResponseEntity.ok(categoriaService.listarTodas());
  }

  @GetMapping("/{id}")
  public ResponseEntity<Categoria> obtenerPorId(@PathVariable Long id) {
    return ResponseEntity.ok(categoriaService.obtenerPorId(id));
  }

  @PostMapping
  public ResponseEntity<Categoria> crear(@Valid @RequestBody Categoria categoria) {
    return ResponseEntity.ok(categoriaService.crear(categoria));
  }

  @PutMapping("/{id}")
  public ResponseEntity<Categoria> actualizar(@PathVariable Long id, @Valid @RequestBody Categoria categoria) {
    return ResponseEntity.ok(categoriaService.actualizar(id, categoria));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<String> eliminar(@PathVariable Long id) {
    categoriaService.eliminar(id);
    return ResponseEntity.ok("Categoría eliminada correctamente");
  }
}
