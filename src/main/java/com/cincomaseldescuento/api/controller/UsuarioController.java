package com.cincomaseldescuento.api.controller;

import com.cincomaseldescuento.api.dto.ApiResponse;
import com.cincomaseldescuento.api.model.Usuario;
import com.cincomaseldescuento.api.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
@Tag(name = "Usuarios", description = "Endpoints para la gestión de usuarios y editores")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping
    @Operation(summary = "Obtener todos los usuarios")
    public ResponseEntity<ApiResponse<List<Usuario>>> getAllUsuarios(HttpServletRequest request) {
        List<Usuario> usuarios = usuarioService.findAll();
        return ResponseEntity.ok(ApiResponse.success(usuarios, "Usuarios recuperados con éxito", request.getRequestURI()));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener un usuario por ID")
    public ResponseEntity<ApiResponse<Usuario>> getUsuarioById(@PathVariable Long id, HttpServletRequest request) {
        Usuario usuario = usuarioService.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id " + id));
        return ResponseEntity.ok(ApiResponse.success(usuario, "Usuario encontrado", request.getRequestURI()));
    }

    @PostMapping
    @Operation(summary = "Crear un nuevo usuario")
    public ResponseEntity<ApiResponse<Usuario>> createUsuario(@RequestBody Usuario usuario, HttpServletRequest request) {
        Usuario saved = usuarioService.save(usuario);
        return ResponseEntity.ok(ApiResponse.success(saved, "Usuario creado correctamente", request.getRequestURI()));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un usuario existente")
    public ResponseEntity<ApiResponse<Usuario>> updateUsuario(@PathVariable Long id, @RequestBody Usuario usuarioDetails, HttpServletRequest request) {
        Usuario updated = usuarioService.update(id, usuarioDetails);
        return ResponseEntity.ok(ApiResponse.success(updated, "Usuario actualizado correctamente", request.getRequestURI()));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un usuario")
    public ResponseEntity<ApiResponse<Void>> deleteUsuario(@PathVariable Long id, HttpServletRequest request) {
        usuarioService.findById(id).orElseThrow(() -> new RuntimeException("Usuario no encontrado con id " + id));
        usuarioService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Usuario eliminado correctamente", request.getRequestURI()));
    }
}