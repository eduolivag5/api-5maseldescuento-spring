package com.cincomaseldescuento.api.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "tipos_articulo")
@Data
public class TipoArticulo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nombre;

    @Column(columnDefinition = "TEXT")
    private String descripcion;
}