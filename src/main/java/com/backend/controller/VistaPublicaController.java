// src/main/java/controller/VistaPublicaController.java
package com.backend.controller;

import java.util.List;
import com.backend.model.Producto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.backend.service.ProductoService;

@RestController
@RequestMapping("/api/publico")
public class VistaPublicaController {

  private final ProductoService productoService;

  public VistaPublicaController(ProductoService productoService) {
    this.productoService = productoService;
  }

  @GetMapping("/productos")
  public ResponseEntity<List<Producto>> listarProductosPublicos() {
    return ResponseEntity.ok(productoService.listarActivos());
  }

  @GetMapping("/productos/categoria/{idCategoria}")
  public ResponseEntity<List<Producto>> listarProductosPorCategoria(@PathVariable Long idCategoria) {
    return ResponseEntity.ok(productoService.listarActivosPorCategoria(idCategoria));
  }
}
