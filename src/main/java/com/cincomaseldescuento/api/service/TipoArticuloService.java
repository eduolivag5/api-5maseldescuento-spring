package com.cincomaseldescuento.api.service;

import com.cincomaseldescuento.api.model.TipoArticulo;
import com.cincomaseldescuento.api.repository.TipoArticuloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TipoArticuloService {

    @Autowired
    private TipoArticuloRepository tipoArticuloRepository;

    public List<TipoArticulo> findAll() {
        return tipoArticuloRepository.findAll();
    }

    public Optional<TipoArticulo> findById(Long id) {
        return tipoArticuloRepository.findById(id);
    }

    public TipoArticulo save(TipoArticulo tipoArticulo) {
        return tipoArticuloRepository.save(tipoArticulo);
    }

    public TipoArticulo update(Long id, TipoArticulo tipoDetails) {
        return tipoArticuloRepository.findById(id).map(tipo -> {
            tipo.setNombre(tipoDetails.getNombre());
            tipo.setDescripcion(tipoDetails.getDescripcion());
            return tipoArticuloRepository.save(tipo);
        }).orElseThrow(() -> new RuntimeException("Tipo de artículo no encontrado con id " + id));
    }

    public void delete(Long id) {
        tipoArticuloRepository.deleteById(id);
    }
}