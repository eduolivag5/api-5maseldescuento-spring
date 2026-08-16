package com.cincomaseldescuento.api.repository;

import com.cincomaseldescuento.api.model.EstadisticaGlobal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EstadisticaGlobalRepository extends JpaRepository<EstadisticaGlobal, Long> {
}