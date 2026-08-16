package com.cincomaseldescuento.api.controller;

import com.cincomaseldescuento.api.model.EstadisticaArticulo;
import com.cincomaseldescuento.api.model.EstadisticaGlobal;
import com.cincomaseldescuento.api.service.EstadisticaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/estadisticas")
@CrossOrigin(origins = "*") // Ajusta según la configuración de tu frontend
public class EstadisticaController {

    @Autowired
    private EstadisticaService estadisticaService;

    // Endpoint para obtener las métricas generales (Ideal para el Dashboard)
    @GetMapping("/globales")
    public ResponseEntity<Map<String, Object>> obtenerGlobales() {
        EstadisticaGlobal globales = estadisticaService.obtenerGlobales();

        Map<String, Object> response = new HashMap<>();
        response.put("error", false);
        response.put("message", "Métricas globales obtenidas con éxito");
        response.put("data", globales);

        return ResponseEntity.ok(response);
    }

    // Endpoint para registrar una vista en un artículo (ej: POST /api/estadisticas/visita/5)
    @PostMapping("/visita/{articuloId}")
    public ResponseEntity<Map<String, Object>> registrarVisita(@PathVariable Long articuloId) {
        estadisticaService.registrarVisitaArticulo(articuloId);

        Map<String, Object> response = new HashMap<>();
        response.put("error", false);
        response.put("message", "Visita registrada correctamente");

        return ResponseEntity.ok(response);
    }

    // Endpoint para consultar las estadísticas de un artículo puntual
    @GetMapping("/articulo/{articuloId}")
    public ResponseEntity<Map<String, Object>> obtenerPorArticulo(@PathVariable Long articuloId) {
        EstadisticaArticulo stats = estadisticaService.obtenerPorArticulo(articuloId);

        Map<String, Object> response = new HashMap<>();
        if (stats != null) {
            response.put("error", false);
            response.put("data", stats);
        } else {
            response.put("error", true);
            response.put("message", "No hay estadísticas registradas para este artículo");
        }

        return ResponseEntity.ok(response);
    }
}