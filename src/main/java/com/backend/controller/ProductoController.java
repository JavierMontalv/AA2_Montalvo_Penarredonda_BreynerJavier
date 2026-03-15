// src/main/java/controller/ProductoController.java
package com.backend.controller;

import jakarta.validation.Valid;
import java.util.List;
import com.backend.model.Producto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.backend.service.ProductoService;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

  private final ProductoService productoService;

  public ProductoController(ProductoService productoService) {
    this.productoService = productoService;
  }

  @GetMapping
  public ResponseEntity<List<Producto>> listar() {
    return ResponseEntity.ok(productoService.listarTodos());
  }

  @GetMapping("/{id}")
  public ResponseEntity<Producto> obtenerPorId(@PathVariable Long id) {
    return ResponseEntity.ok(productoService.obtenerPorId(id));
  }

  @PostMapping
  public ResponseEntity<Producto> crear(@Valid @RequestBody Producto producto) {
    return ResponseEntity.ok(productoService.crear(producto));
  }

  @PutMapping("/{id}")
  public ResponseEntity<Producto> actualizar(@PathVariable Long id, @Valid @RequestBody Producto producto) {
    return ResponseEntity.ok(productoService.actualizar(id, producto));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<String> eliminar(@PathVariable Long id) {
    productoService.eliminar(id);
    return ResponseEntity.ok("Producto eliminado correctamente");
  }
}
