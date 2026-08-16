package com.cincomaseldescuento.api.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "estadisticas_globales")
public class EstadisticaGlobal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "visitas_totales")
    private Long visitasTotales = 0L;

    @Column(name = "articulos_publicados")
    private Integer articulosPublicados = 0;

    @Column(name = "usuarios_activos")
    private Integer usuariosActivos = 0;

    @Column(name = "ultima_actualizacion")
    private LocalDateTime ultimaActualizacion = LocalDateTime.now();

    @PreUpdate
    @PrePersist
    public void preUpdate() {
        this.ultimaActualizacion = LocalDateTime.now();
    }
}