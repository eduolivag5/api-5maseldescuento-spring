package com.cincomaseldescuento.api.repository;

import com.cincomaseldescuento.api.model.Imagen;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ImagenRepository extends JpaRepository<Imagen, Long> {
    // Puedes añadir métodos personalizados de búsqueda si lo necesitas, por ejemplo:
    // List<Imagen> findByNombreContainingIgnoreCase(String nombre);
}