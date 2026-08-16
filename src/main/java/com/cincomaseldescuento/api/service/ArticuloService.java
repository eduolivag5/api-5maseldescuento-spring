package com.cincomaseldescuento.api.service;

import com.cincomaseldescuento.api.model.Articulo;
import com.cincomaseldescuento.api.repository.ArticuloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ArticuloService {

    @Autowired
    private ArticuloRepository articuloRepository;

    public List<Articulo> findAll() {
        return articuloRepository.findAll();
    }

    public Optional<Articulo> findById(Long id) {
        return articuloRepository.findById(id);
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
            articulo.setImagenPortada(articuloDetails.getImagenPortada());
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