package com.cincomaseldescuento.api.repository;

import com.cincomaseldescuento.api.model.Imagen;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ImagenRepository extends JpaRepository<Imagen, Long> {
    Optional<Imagen> findByNombre(String nombre);

    @Query("SELECT i FROM Imagen i ORDER BY i.id DESC")
    List<Imagen> findAllOrderedByDesc();
}