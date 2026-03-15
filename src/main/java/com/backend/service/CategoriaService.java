// src/main/java/service/CategoriaService.java
package com.backend.service;

import java.util.List;
import com.backend.model.Categoria;
import org.springframework.stereotype.Service;
import com.backend.repository.CategoriaRepository;

@Service
public class CategoriaService {

  private final CategoriaRepository categoriaRepository;

  public CategoriaService(CategoriaRepository categoriaRepository) {
    this.categoriaRepository = categoriaRepository;
  }

  public List<Categoria> listarTodas() {
    return categoriaRepository.findAll();
  }

  public Categoria obtenerPorId(Long id) {
    return categoriaRepository.findById(id)
      .orElseThrow(() -> new RuntimeException("Categoría no encontrada con id: " + id));
  }

  public Categoria crear(Categoria categoria) {
    if (categoriaRepository.existsByNombre(categoria.getNombre())) {
      throw new RuntimeException("La categoría ya existe");
    }

    return categoriaRepository.save(categoria);
  }

  public Categoria actualizar(Long id, Categoria categoriaActualizada) {
    Categoria categoria = obtenerPorId(id);

    categoria.setNombre(categoriaActualizada.getNombre());
    categoria.setDescripcion(categoriaActualizada.getDescripcion());
    categoria.setActivo(categoriaActualizada.getActivo());

    return categoriaRepository.save(categoria);
  }

  public void eliminar(Long id) {
    Categoria categoria = obtenerPorId(id);
    categoriaRepository.delete(categoria);
  }
}
