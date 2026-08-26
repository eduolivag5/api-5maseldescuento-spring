package com.cincomaseldescuento.api.controller;

import com.cincomaseldescuento.api.dto.ApiResponse;
import com.cincomaseldescuento.api.dto.ArticuloConStatsDTO;
import com.cincomaseldescuento.api.dto.ArticuloResumenDTO;
import com.cincomaseldescuento.api.model.Articulo;
import com.cincomaseldescuento.api.service.ArticuloService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/articulos")
@CrossOrigin(origins = "*")
@Tag(name = "Artículos", description = "Endpoints para la gestión completa de artículos")
public class ArticuloController {

    @Autowired
    private ArticuloService articuloService;

    @GetMapping
    @Operation(summary = "Obtener listado resumido de artículos con filtros opcionales por límite, categoría y tipo de artículo")
    public ResponseEntity<ApiResponse<List<ArticuloResumenDTO>>> getAllArticulos(
            @RequestParam(required = false) Integer limit,
            @RequestParam(required = false) Long categoria,
            @RequestParam(required = false) Long tipoArticulo,
            HttpServletRequest request) {

        // Llamamos al servicio pasando los parámetros con sus nuevos nombres
        List<ArticuloResumenDTO> articulosResumen = articuloService.findAllResumen(limit, categoria, tipoArticulo);

        String mensaje = "Listado de artículos recuperado con éxito";
        if (limit != null) {
            mensaje = "Los " + limit + " artículos más recientes recuperados con éxito";
        }

        return ResponseEntity.ok(ApiResponse.success(articulosResumen, mensaje, request.getRequestURI()));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener un artículo por ID con sus estadísticas y contenido completo")
    public ResponseEntity<ApiResponse<ArticuloConStatsDTO>> getArticuloById(@PathVariable Long id, HttpServletRequest request) {
        ArticuloConStatsDTO articuloConStats = articuloService.findByIdWithStats(id)
                .orElseThrow(() -> new RuntimeException("Artículo no encontrado con id " + id));
        return ResponseEntity.ok(ApiResponse.success(articuloConStats, "Artículo y estadísticas encontrados", request.getRequestURI()));
    }

    @GetMapping("/slug/{slug}")
    @Operation(summary = "Obtener un artículo por su slug")
    public ResponseEntity<ApiResponse<Articulo>> getArticuloBySlug(@PathVariable String slug, HttpServletRequest request) {
        Articulo articulo = articuloService.findBySlug(slug)
                .orElseThrow(() -> new RuntimeException("Artículo no encontrado con slug: " + slug));
        return ResponseEntity.ok(ApiResponse.success(articulo, "Artículo encontrado por slug", request.getRequestURI()));
    }

    @PostMapping
    @Operation(summary = "Crear un nuevo artículo")
    public ResponseEntity<ApiResponse<Articulo>> createArticulo(@RequestBody Articulo articulo, HttpServletRequest request) {
        Articulo saved = articuloService.save(articulo);
        return ResponseEntity.ok(ApiResponse.success(saved, "Artículo creado correctamente", request.getRequestURI()));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un artículo existente")
    public ResponseEntity<ApiResponse<Articulo>> updateArticulo(@PathVariable Long id, @RequestBody Articulo articuloDetails, HttpServletRequest request) {
        Articulo updated = articuloService.update(id, articuloDetails);
        return ResponseEntity.ok(ApiResponse.success(updated, "Artículo actualizado correctamente", request.getRequestURI()));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un artículo")
    public ResponseEntity<ApiResponse<Void>> deleteArticulo(@PathVariable Long id, HttpServletRequest request) {
        articuloService.findById(id).orElseThrow(() -> new RuntimeException("Artículo no encontrado con id " + id));
        articuloService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Artículo eliminado correctamente", request.getRequestURI()));
    }
}