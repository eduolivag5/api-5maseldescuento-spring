package com.cincomaseldescuento.api.service;

import com.cincomaseldescuento.api.dto.ArticuloConStatsDTO;
import com.cincomaseldescuento.api.dto.ArticuloResumenDTO;
import com.cincomaseldescuento.api.model.Articulo;
import com.cincomaseldescuento.api.model.EstadisticaArticulo;
import com.cincomaseldescuento.api.repository.ArticuloRepository;
import com.cincomaseldescuento.api.repository.EstadisticaArticuloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class ArticuloService {

    @Autowired
    private ArticuloRepository articuloRepository;

    @Autowired
    private EstadisticaArticuloRepository estadisticaArticuloRepository;

    // 1. Listado general con soporte de límite y DTO resumido (sin contenido denso)
    public List<ArticuloResumenDTO> findAllResumen(Integer limit, Long categoria, Long tipoArticulo) {
        List<Articulo> articulos = articuloRepository.findByFiltersOrderedByCreatedAtDesc(categoria, tipoArticulo);

        Stream<Articulo> stream = articulos.stream();

        if (limit != null && limit > 0) {
            stream = stream.limit(limit);
        }

        return stream.map(ArticuloResumenDTO::new).collect(Collectors.toList());
    }

    // Sobrecarga por compatibilidad si se llama sin filtros
    public List<ArticuloResumenDTO> findAllResumen(Integer limit) {
        return findAllResumen(limit, null, null);
    }

    // 2. Detalle completo por ID con DTO original (incluye contenido completo)
    public Optional<ArticuloConStatsDTO> findByIdWithStats(Long id) {
        Optional<Articulo> articuloOpt = articuloRepository.findById(id);
        if (articuloOpt.isPresent()) {
            Articulo articulo = articuloOpt.get();
            EstadisticaArticulo stats = estadisticaArticuloRepository.findByArticuloId(id).orElse(null);
            return Optional.of(new ArticuloConStatsDTO(articulo, stats));
        }
        return Optional.empty();
    }

    public List<Articulo> findAll() {
        return articuloRepository.findAll();
    }

    public Optional<Articulo> findById(Long id) {
        return articuloRepository.findById(id);
    }

    // Método para buscar por slug
    public Optional<Articulo> findBySlug(String slug) {
        return articuloRepository.findBySlug(slug);
    }

    public Articulo save(Articulo articulo) {
        articulo.setCreatedAt(LocalDateTime.now());
        articulo.setUpdatedAt(LocalDateTime.now());
        return articuloRepository.save(articulo);
    }

    public Articulo update(Long id, Articulo articuloDetails) {
        return articuloRepository.findById(id).map(articulo -> {
            articulo.setTitulo(articuloDetails.getTitulo());
            articulo.setSlug(articuloDetails.getSlug());
            articulo.setResumen(articuloDetails.getResumen());
            articulo.setContenido(articuloDetails.getContenido());
            articulo.setPublicado(articuloDetails.getPublicado());
            articulo.setCategoria(articuloDetails.getCategoria());
            articulo.setBadge(articuloDetails.getBadge());
            articulo.setTipoArticulo(articuloDetails.getTipoArticulo());
            articulo.setUsuario(articuloDetails.getUsuario());
            articulo.setUpdatedAt(LocalDateTime.now());
            return articuloRepository.save(articulo);
        }).orElseThrow(() -> new RuntimeException("Artículo no encontrado con id " + id));
    }

    public void delete(Long id) {
        articuloRepository.deleteById(id);
    }
}