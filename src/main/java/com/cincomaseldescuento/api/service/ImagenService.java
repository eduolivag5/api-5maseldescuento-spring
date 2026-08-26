package com.cincomaseldescuento.api.service;

import com.cincomaseldescuento.api.model.Imagen;
import com.cincomaseldescuento.api.repository.ImagenRepository;
import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class ImagenService {

    private final ImagenRepository imagenRepository;
    private Cloudinary cloudinary;

    @Value("${cloudinary.cloud-name}")
    private String cloudName;

    @Value("${cloudinary.api-key}")
    private String apiKey;

    @Value("${cloudinary.api-secret}")
    private String apiSecret;

    public ImagenService(ImagenRepository imagenRepository) {
        this.imagenRepository = imagenRepository;
    }

    // Inicializamos Cloudinary una vez cargadas las propiedades
    @PostConstruct
    public void initCloudinary() {
        this.cloudinary = new Cloudinary(ObjectUtils.asMap(
                "cloud_name", cloudName,
                "api_key", apiKey,
                "api_secret", apiSecret,
                "secure", true
        ));
    }

    public List<Imagen> listarTodas(Integer limit) {
        List<Imagen> imagenes = imagenRepository.findAllOrderedByDesc();

        if (limit != null && limit > 0) {
            return imagenes.stream().limit(limit).toList();
        }

        return imagenes;
    }

    public Optional<Imagen> obtenerPorId(Long id) {
        return imagenRepository.findById(id);
    }

    public Imagen guardar(Imagen imagen) {
        return imagenRepository.save(imagen);
    }

    public Imagen subirYGuardar(MultipartFile file, String nombre, String etiquetasRaw) throws Exception {
        // 0. Comprobar si ya existe una imagen registrada con ese mismo nombre
        Optional<Imagen> imagenExistente = imagenRepository.findByNombre(nombre);
        if (imagenExistente.isPresent()) {
            // Si ya existe, no se vuelve a subir a Cloudinary y se retorna la existente
            return imagenExistente.get();
        }

        // 1. Subir a Cloudinary
        Map uploadResult = cloudinary.uploader().upload(file.getBytes(), ObjectUtils.emptyMap());
        String url = (String) uploadResult.get("secure_url");

        // 2. Procesar etiquetas: convertir String "a, b, c" a List ["a", "b", "c"]
        List<String> listaEtiquetas = null;
        if (etiquetasRaw != null && !etiquetasRaw.isEmpty()) {
            listaEtiquetas = java.util.Arrays.stream(etiquetasRaw.split(","))
                    .map(String::trim)
                    .filter(t -> !t.isEmpty())
                    .toList();
        }

        // 3. Crear objeto y guardar en DB
        Imagen nuevaImagen = new Imagen();
        nuevaImagen.setNombre(nombre);
        nuevaImagen.setUrl(url);
        nuevaImagen.setEtiquetas(listaEtiquetas);

        return imagenRepository.save(nuevaImagen);
    }

    // Método centralizado para eliminar de Cloudinary y de la BD
    public boolean eliminarImagenConCloudinary(Long id) throws Exception {
        Optional<Imagen> imagenOpt = imagenRepository.findById(id);

        if (imagenOpt.isPresent()) {
            Imagen imagen = imagenOpt.get();

            // 1. Extraer el public_id de la URL
            String publicId = extraerPublicId(imagen.getUrl());

            // 2. Borrar de Cloudinary si el ID es válido
            if (publicId != null && !publicId.isEmpty()) {
                cloudinary.uploader().destroy(publicId, ObjectUtils.emptyMap());
            }

            // 3. Borrar de la base de datos local usando el repositorio
            imagenRepository.deleteById(id);
            return true;
        }

        return false;
    }

    // Método auxiliar para extraer el "public_id" de la URL
    private String extraerPublicId(String url) {
        try {
            if (url == null || !url.contains("/upload/")) return null;
            String[] partes = url.split("/upload/");
            String ruta = partes[1];
            ruta = ruta.replaceFirst("^v\\d+/", "");
            int ultimoPunto = ruta.lastIndexOf('.');
            if (ultimoPunto != -1) {
                ruta = ruta.substring(0, ultimoPunto);
            }
            return ruta;
        } catch (Exception e) {
            return null;
        }
    }
}