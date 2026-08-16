package com.cincomaseldescuento.api.controller;

import com.cincomaseldescuento.api.dto.ApiResponse;
import com.cincomaseldescuento.api.model.TipoArticulo;
import com.cincomaseldescuento.api.service.TipoArticuloService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tipos-articulo")
@CrossOrigin(origins = "*")
@Tag(name = "Tipos de Artículo", description = "Endpoints para la gestión de los tipos de ubicación de los artículos (portada, principal, submenu...)")
public class TipoArticuloController {

    @Autowired
    private TipoArticuloService tipoArticuloService;

    @GetMapping
    @Operation(summary = "Obtener todos los tipos de artículo")
    public ResponseEntity<ApiResponse<List<TipoArticulo>>> getAllTipos(HttpServletRequest request) {
        List<TipoArticulo> tipos = tipoArticuloService.findAll();
        return ResponseEntity.ok(ApiResponse.success(tipos, "Tipos de artículo recuperados con éxito", request.getRequestURI()));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener un tipo de artículo por ID")
    public ResponseEntity<ApiResponse<TipoArticulo>> getTipoById(@PathVariable Long id, HttpServletRequest request) {
        TipoArticulo tipoArticulo = tipoArticuloService.findById(id)
                .orElseThrow(() -> new RuntimeException("Tipo de artículo no encontrado con id " + id));
        return ResponseEntity.ok(ApiResponse.success(tipoArticulo, "Tipo de artículo encontrado", request.getRequestURI()));
    }

    @PostMapping
    @Operation(summary = "Crear un nuevo tipo de artículo")
    public ResponseEntity<ApiResponse<TipoArticulo>> createTipo(@RequestBody TipoArticulo tipoArticulo, HttpServletRequest request) {
        TipoArticulo saved = tipoArticuloService.save(tipoArticulo);
        return ResponseEntity.ok(ApiResponse.success(saved, "Tipo de artículo creado correctamente", request.getRequestURI()));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un tipo de artículo existente")
    public ResponseEntity<ApiResponse<TipoArticulo>> updateTipo(@PathVariable Long id, @RequestBody TipoArticulo tipoDetails, HttpServletRequest request) {
        TipoArticulo updated = tipoArticuloService.update(id, tipoDetails);
        return ResponseEntity.ok(ApiResponse.success(updated, "Tipo de artículo actualizado correctamente", request.getRequestURI()));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un tipo de artículo")
    public ResponseEntity<ApiResponse<Void>> deleteTipo(@PathVariable Long id, HttpServletRequest request) {
        tipoArticuloService.findById(id).orElseThrow(() -> new RuntimeException("Tipo de artículo no encontrado con id " + id));
        tipoArticuloService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Tipo de artículo eliminado correctamente", request.getRequestURI()));
    }
}