// src/main/java/service/ProductoService.java
package com.backend.service;

import java.util.List;
import com.backend.model.Categoria;
import com.backend.model.Producto;
import org.springframework.stereotype.Service;
import com.backend.repository.ProductoRepository;

@Service
public class ProductoService {

  private final ProductoRepository productoRepository;
  private final CategoriaService categoriaService;

  public ProductoService(ProductoRepository productoRepository, CategoriaService categoriaService) {
    this.productoRepository = productoRepository;
    this.categoriaService = categoriaService;
  }

  public List<Producto> listarTodos() {
    return productoRepository.findAll();
  }

  public List<Producto> listarActivos() {
    return productoRepository.findByActivoTrue();
  }

  public List<Producto> listarActivosPorCategoria(Long categoriaId) {
    return productoRepository.findByActivoTrueAndCategoriaId(categoriaId);
  }

  public Producto obtenerPorId(Long id) {
    return productoRepository.findById(id)
      .orElseThrow(() -> new RuntimeException("Producto no encontrado con id: " + id));
  }

  public Producto crear(Producto producto) {
    Categoria categoria = categoriaService.obtenerPorId(producto.getCategoria().getId());
    producto.setCategoria(categoria);
    return productoRepository.save(producto);
  }

  public Producto actualizar(Long id, Producto productoActualizado) {
    Producto producto = obtenerPorId(id);
    Categoria categoria = categoriaService.obtenerPorId(productoActualizado.getCategoria().getId());

    producto.setNombre(productoActualizado.getNombre());
    producto.setDescripcion(productoActualizado.getDescripcion());
    producto.setPrecio(productoActualizado.getPrecio());
    producto.setStock(productoActualizado.getStock());
    producto.setImagenUrl(productoActualizado.getImagenUrl());
    producto.setActivo(productoActualizado.getActivo());
    producto.setCategoria(categoria);

    return productoRepository.save(producto);
  }

  public void eliminar(Long id) {
    Producto producto = obtenerPorId(id);
    productoRepository.delete(producto);
  }
}
