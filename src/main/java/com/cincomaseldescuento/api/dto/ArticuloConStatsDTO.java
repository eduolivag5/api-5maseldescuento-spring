package com.cincomaseldescuento.api.dto;

import com.cincomaseldescuento.api.model.Articulo;
import com.cincomaseldescuento.api.model.EstadisticaArticulo;

public class ArticuloConStatsDTO {
    private Articulo articulo;
    private EstadisticaArticulo estadisticas;

    public ArticuloConStatsDTO(Articulo articulo, EstadisticaArticulo estadisticas) {
        this.articulo = articulo;
        if (estadisticas != null) {
            this.estadisticas = estadisticas;
        } else {
            // Si no tiene estadísticas creadas todavía, le asignamos valores por defecto con setters
            EstadisticaArticulo porDefecto = new EstadisticaArticulo();
            porDefecto.setArticuloId(articulo.getId());
            porDefecto.setVistas(0L);
            this.estadisticas = porDefecto;
        }
    }

    public Articulo getArticulo() { return articulo; }
    public EstadisticaArticulo getEstadisticas() { return estadisticas; }
}