package com.cincomaseldescuento.api.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "estadisticas_articulo")
public class EstadisticaArticulo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "articulo_id", nullable = false, unique = true)
    private Long articuloId;

    private Long vistas = 0L;

    private Integer likes = 0;

    @Column(name = "tiempo_promedio_segundos")
    private Integer tiempoPromedioSegundos = 0;

    @Column(name = "ultima_visita")
    private LocalDateTime ultimaVisita = LocalDateTime.now();

    @PreUpdate
    @PrePersist
    public void preUpdate() {
        this.ultimaVisita = LocalDateTime.now();
    }
}