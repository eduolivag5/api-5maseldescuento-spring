package com.cincomaseldescuento.api.controller;

import com.cincomaseldescuento.api.dto.ApiResponse;
import com.cincomaseldescuento.api.model.Imagen;
import com.cincomaseldescuento.api.service.ImagenService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/galeria")
@CrossOrigin(origins = "*")
public class ImagenController {

    private final ImagenService imagenService;

    public ImagenController(ImagenService imagenService) {
        this.imagenService = imagenService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Imagen>>> listar(
            @RequestParam(required = false) Integer limit,
            HttpServletRequest request) {

        List<Imagen> imagenes = imagenService.listarTodas(limit);

        String mensaje = (limit != null)
                ? "Las " + limit + " imágenes más recientes obtenidas correctamente"
                : "Listado de imágenes obtenido correctamente";

        ApiResponse<List<Imagen>> response = ApiResponse.success(
                imagenes,
                mensaje,
                request.getRequestURI()
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Imagen>> obtenerPorId(@PathVariable Long id, HttpServletRequest request) {
        return imagenService.obtenerPorId(id)
                .map(imagen -> ResponseEntity.ok(
                        ApiResponse.success(imagen, "Imagen encontrada", request.getRequestURI())
                ))
                .orElse(ResponseEntity.status(404).body(
                        ApiResponse.error("No se encontró la imagen con ID: " + id, request.getRequestURI())
                ));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Imagen>> subir(
            @RequestParam("file") MultipartFile file,
            @RequestParam("nombre") String nombre,
            @RequestParam(value = "etiquetas", required = false) String etiquetas,
            HttpServletRequest request) {
        try {
            Imagen guardada = imagenService.subirYGuardar(file, nombre, etiquetas);
            ApiResponse<Imagen> response = ApiResponse.success(
                    guardada,
                    "Imagen subida correctamente",
                    request.getRequestURI()
            );
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            e.printStackTrace();
            ApiResponse<Imagen> errorResponse = ApiResponse.error(
                    "Error al subir la imagen: " + e.getMessage(),
                    request.getRequestURI()
            );
            return ResponseEntity.status(500).body(errorResponse);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Imagen>> actualizar(
            @PathVariable Long id,
            @RequestBody Imagen imagenDetails,
            HttpServletRequest request) {
        return imagenService.obtenerPorId(id)
                .map(imagenExistente -> {
                    imagenExistente.setNombre(imagenDetails.getNombre());
                    imagenExistente.setUrl(imagenDetails.getUrl());
                    imagenExistente.setEtiquetas(imagenDetails.getEtiquetas());
                    Imagen actualizada = imagenService.guardar(imagenExistente);

                    return ResponseEntity.ok(
                            ApiResponse.success(actualizada, "Imagen actualizada correctamente", request.getRequestURI())
                    );
                })
                .orElse(ResponseEntity.status(404).body(
                        ApiResponse.error("No se encontró la imagen con ID: " + id, request.getRequestURI())
                ));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> eliminar(@PathVariable Long id, HttpServletRequest request) {
        try {
            boolean eliminado = imagenService.eliminarImagenConCloudinary(id);

            if (eliminado) {
                ApiResponse<Void> response = ApiResponse.success(
                        null,
                        "Imagen eliminada de Cloudinary y la base de datos.",
                        request.getRequestURI()
                );
                return ResponseEntity.ok(response);
            } else {
                ApiResponse<Void> response = ApiResponse.error(
                        "No se encontró la imagen con ID: " + id,
                        request.getRequestURI()
                );
                return ResponseEntity.status(404).body(response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            ApiResponse<Void> response = ApiResponse.error(
                    "Error al eliminar la imagen: " + e.getMessage(),
                    request.getRequestURI()
            );
            return ResponseEntity.status(500).body(response);
        }
    }
}