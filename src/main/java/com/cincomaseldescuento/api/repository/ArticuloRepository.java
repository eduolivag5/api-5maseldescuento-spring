package com.cincomaseldescuento.api.repository;

import com.cincomaseldescuento.api.model.Articulo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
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

    // NUEVO: Traer todos ordenados por fecha descendente (para el límite)
    @Query("SELECT a FROM Articulo a LEFT JOIN FETCH a.imagen ORDER BY a.createdAt DESC")
    List<Articulo> findAllOrderedByCreatedAtDesc();
}