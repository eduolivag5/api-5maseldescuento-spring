package com.cincomaseldescuento.api.service;

import com.cincomaseldescuento.api.model.EstadisticaArticulo;
import com.cincomaseldescuento.api.model.EstadisticaGlobal;
import com.cincomaseldescuento.api.repository.ArticuloRepository;
import com.cincomaseldescuento.api.repository.EstadisticaArticuloRepository;
import com.cincomaseldescuento.api.repository.EstadisticaGlobalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EstadisticaService {

    @Autowired
    private EstadisticaGlobalRepository globalRepository;

    @Autowired
    private EstadisticaArticuloRepository articuloRepository;

    @Autowired
    private ArticuloRepository articuloRepo; // Repositorio de artículos para contar los publicados

    // Obtener métricas globales calculando los publicados en tiempo real
    public EstadisticaGlobal obtenerGlobales() {
        EstadisticaGlobal globales = globalRepository.findById(1L).orElseGet(() -> {
            EstadisticaGlobal nueva = new EstadisticaGlobal();
            nueva.setId(1L);
            return globalRepository.save(nueva);
        });

        // Contar artículos reales publicados desde la base de datos
        long totalPublicados = articuloRepo.countByPublicadoTrue(); // Asegúrate de tener este método en tu ArticuloRepository
        globales.setArticulosPublicados((int) totalPublicados);

        return globales;
    }

    @Transactional
    public void registrarVisitaArticulo(Long articuloId) {
        // 1. Actualizar global
        EstadisticaGlobal globales = obtenerGlobales();
        globales.setVisitasTotales(globales.getVisitasTotales() + 1);
        globalRepository.save(globales);

        // 2. Actualizar artículo
        EstadisticaArticulo estArticulo = articuloRepository.findByArticuloId(articuloId)
                .orElseGet(() -> {
                    EstadisticaArticulo nueva = new EstadisticaArticulo();
                    nueva.setArticuloId(articuloId);
                    return nueva;
                });

        estArticulo.setVistas(estArticulo.getVistas() + 1);
        articuloRepository.save(estArticulo);
    }

    public EstadisticaArticulo obtenerPorArticulo(Long articuloId) {
        return articuloRepository.findByArticuloId(articuloId).orElse(null);
    }
}