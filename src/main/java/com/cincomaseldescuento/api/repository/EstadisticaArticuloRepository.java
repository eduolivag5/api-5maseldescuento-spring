package com.cincomaseldescuento.api.repository;

import com.cincomaseldescuento.api.model.EstadisticaArticulo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface EstadisticaArticuloRepository extends JpaRepository<EstadisticaArticulo, Long> {
    Optional<EstadisticaArticulo> findByArticuloId(Long articuloId);
}