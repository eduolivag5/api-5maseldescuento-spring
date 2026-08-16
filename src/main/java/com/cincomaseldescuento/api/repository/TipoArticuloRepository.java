package com.cincomaseldescuento.api.repository;

import com.cincomaseldescuento.api.model.TipoArticulo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TipoArticuloRepository extends JpaRepository<TipoArticulo, Long> {
    Optional<TipoArticulo> findByNombre(String nombre);
}
