package com.cincomaseldescuento.api.repository;

import com.cincomaseldescuento.api.model.Articulo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ArticuloRepository extends JpaRepository<Articulo, Long> {
    Optional<Articulo> findBySlug(String slug);
    List<Articulo> findByPublicadoTrue();
    long countByPublicadoTrue();

    @Query("SELECT a FROM Articulo a LEFT JOIN FETCH a.imagen")
    List<Articulo> findAllWithImagen();

    @Query("SELECT a FROM Articulo a LEFT JOIN FETCH a.imagen ORDER BY a.createdAt DESC")
    List<Articulo> findAllOrderedByCreatedAtDesc();

    // NUEVO: Filtrado opcional por categoría y/o tipo de artículo ordenados por fecha
    @Query("SELECT a FROM Articulo a LEFT JOIN FETCH a.imagen " +
            "WHERE (:categoriaId IS NULL OR a.categoria.id = :categoriaId) " +
            "AND (:tipoArticuloId IS NULL OR a.tipoArticulo.id = :tipoArticuloId) " +
            "ORDER BY a.createdAt DESC")
    List<Articulo> findByFiltersOrderedByCreatedAtDesc(
            @Param("categoriaId") Long categoriaId,
            @Param("tipoArticuloId") Long tipoArticuloId
    );
}