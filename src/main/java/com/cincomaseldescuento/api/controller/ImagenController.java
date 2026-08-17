package com.cincomaseldescuento.api.controller;

import com.cincomaseldescuento.api.model.Imagen;
import com.cincomaseldescuento.api.service.ImagenService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/galeria")
@CrossOrigin(origins = "*")
public class ImagenController {

    private final ImagenService imagenService;

    public ImagenController(ImagenService imagenService) {
        this.imagenService = imagenService;
    }

    @GetMapping
    public List<Imagen> listar() {
        return imagenService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Imagen> obtenerPorId(@PathVariable Long id) {
        return imagenService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Imagen> subir(
            @RequestParam("file") MultipartFile file,
            @RequestParam("nombre") String nombre,
            @RequestParam(value = "etiquetas", required = false) String etiquetas) { // AÑADE required = false
        try {
            Imagen guardada = imagenService.subirYGuardar(file, nombre, etiquetas);
            return ResponseEntity.ok(guardada);
        } catch (Exception e) {
            e.printStackTrace(); // Útil para ver el error exacto en consola
            return ResponseEntity.status(500).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Imagen> actualizar(@PathVariable Long id, @RequestBody Imagen imagenDetails) {
        return imagenService.obtenerPorId(id)
                .map(imagenExistente -> {
                    imagenExistente.setNombre(imagenDetails.getNombre());
                    imagenExistente.setUrl(imagenDetails.getUrl());
                    imagenExistente.setEtiquetas(imagenDetails.getEtiquetas());
                    return ResponseEntity.ok(imagenService.guardar(imagenExistente));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> eliminar(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();

        try {
            boolean eliminado = imagenService.eliminarImagenConCloudinary(id);

            if (eliminado) {
                response.put("success", true);
                response.put("message", "Imagen eliminada de Cloudinary y la base de datos.");
                return ResponseEntity.ok(response);
            } else {
                response.put("success", false);
                response.put("message", "No se encontró la imagen con ID: " + id);
                return ResponseEntity.status(404).body(response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.put("success", false);
            response.put("message", "Error al eliminar la imagen: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
}