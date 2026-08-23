package com.cincomaseldescuento.api.service;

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

@Service
public class ArticuloService {

    @Autowired
    private ArticuloRepository articuloRepository;

    @Autowired
    private EstadisticaArticuloRepository estadisticaArticuloRepository;

    // ==========================================
    // AQUÍ ESTÁ EL DTO Y SU CONSTRUCTOR ACTUALIZADO
    // ==========================================
    public static class ArticuloConStatsDTO {
        private Articulo articulo;
        private EstadisticaArticulo estadisticas;

        public ArticuloConStatsDTO(Articulo articulo, EstadisticaArticulo estadisticas) {
            this.articulo = articulo;
            if (estadisticas != null) {
                this.estadisticas = estadisticas;
            } else {
                // Si no tiene estadísticas creadas todavía, le asignamos valores por defecto con setters
                EstadisticaArticulo porDefecto = new EstadisticaArticulo();
                porDefecto.setArticuloId(articulo.getId());
                porDefecto.setVistas(0L);
                this.estadisticas = porDefecto;
            }
        }

        public Articulo getArticulo() { return articulo; }
        public EstadisticaArticulo getEstadisticas() { return estadisticas; }
    }

    public List<ArticuloConStatsDTO> findAllWithStats() {
        // Usamos el nuevo método que hace el join fetch
        List<Articulo> articulos = articuloRepository.findAllWithImagen();

        return articulos.stream().map(articulo -> {
            // Al usar join fetch, articulo.getImagen() ya contendrá los datos
            EstadisticaArticulo stats = estadisticaArticuloRepository.findByArticuloId(articulo.getId()).orElse(null);
            return new ArticuloConStatsDTO(articulo, stats);
        }).collect(Collectors.toList());
    }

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

    // Nuevo método para buscar por slug (requiere que el repositorio disponga de findBySlug)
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