package com.cincomaseldescuento.api.dto;

import com.cincomaseldescuento.api.model.Articulo;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class ArticuloResumenDTO {

    private final Long id;
    private final String titulo;
    private final String slug;
    private final String resumen;
    private final String badge;
    private final Boolean publicado;
    private final LocalDateTime createdAt;

    private CategoriaResumenDTO categoria;

    // Ahora tipoArticulo es directamente el ID (Long) o null si no tiene
    private Long tipoArticuloId;

    // Imagen simplificada (solo id, nombre y url)
    private ImagenResumenDTO imagen;

    // Se elimina el usuario por completo del modo resumen

    public ArticuloResumenDTO(Articulo articulo) {
        this.id = articulo.getId();
        this.titulo = articulo.getTitulo();
        this.slug = articulo.getSlug();
        this.resumen = articulo.getResumen();
        this.badge = articulo.getBadge();
        this.publicado = articulo.getPublicado();
        this.createdAt = articulo.getCreatedAt();

        if (articulo.getCategoria() != null) {
            this.categoria = new CategoriaResumenDTO(
                    articulo.getCategoria().getId(),
                    articulo.getCategoria().getNombre()
            );
        }

        // Extraer únicamente el ID del tipo de artículo si existe
        if (articulo.getTipoArticulo() != null) {
            this.tipoArticuloId = articulo.getTipoArticulo().getId();
        }

        // Mapear imagen solo con id, nombre y url
        if (articulo.getImagen() != null) {
            this.imagen = new ImagenResumenDTO(
                    articulo.getImagen().getId(),
                    articulo.getImagen().getNombre(),
                    articulo.getImagen().getUrl()
            );
        }
    }

    @Getter
    public static class CategoriaResumenDTO {
        private final Long id;
        private final String nombre;

        public CategoriaResumenDTO(Long id, String nombre) {
            this.id = id;
            this.nombre = nombre;
        }
    }

    // --- Sub-DTO interno para la imagen ---
    @Getter
    public static class ImagenResumenDTO {
        private final Long id;
        private final String nombre;
        private final String url;

        public ImagenResumenDTO(Long id, String nombre, String url) {
            this.id = id;
            this.nombre = nombre;
            this.url = url;
        }
    }
}