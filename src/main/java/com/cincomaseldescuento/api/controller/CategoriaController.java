package com.cincomaseldescuento.api.controller;

import com.cincomaseldescuento.api.dto.ApiResponse;
import com.cincomaseldescuento.api.model.Categoria;
import com.cincomaseldescuento.api.service.CategoriaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categorias")
@CrossOrigin(origins = "*")
@Tag(name = "Categorías", description = "Endpoints para la gestión de categorías de artículos")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @GetMapping
    @Operation(summary = "Obtener todas las categorías")
    public ResponseEntity<ApiResponse<List<Categoria>>> getAllCategorias(HttpServletRequest request) {
        List<Categoria> categorias = categoriaService.findAll();
        return ResponseEntity.ok(ApiResponse.success(categorias, "Categorías recuperadas con éxito", request.getRequestURI()));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener una categoría por ID")
    public ResponseEntity<ApiResponse<Categoria>> getCategoriaById(@PathVariable Long id, HttpServletRequest request) {
        Categoria categoria = categoriaService.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada con id " + id));
        return ResponseEntity.ok(ApiResponse.success(categoria, "Categoría encontrada", request.getRequestURI()));
    }

    @PostMapping
    @Operation(summary = "Crear una nueva categoría")
    public ResponseEntity<ApiResponse<Categoria>> createCategoria(@RequestBody Categoria categoria, HttpServletRequest request) {
        Categoria saved = categoriaService.save(categoria);
        return ResponseEntity.ok(ApiResponse.success(saved, "Categoría creada correctamente", request.getRequestURI()));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar una categoría existente")
    public ResponseEntity<ApiResponse<Categoria>> updateCategoria(@PathVariable Long id, @RequestBody Categoria categoriaDetails, HttpServletRequest request) {
        Categoria updated = categoriaService.update(id, categoriaDetails);
        return ResponseEntity.ok(ApiResponse.success(updated, "Categoría actualizada correctamente", request.getRequestURI()));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar una categoría")
    public ResponseEntity<ApiResponse<Void>> deleteCategoria(@PathVariable Long id, HttpServletRequest request) {
        categoriaService.findById(id).orElseThrow(() -> new RuntimeException("Categoría no encontrada con id " + id));
        categoriaService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Categoría eliminada correctamente", request.getRequestURI()));
    }
}