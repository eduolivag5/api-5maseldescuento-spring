package com.cincomaseldescuento.api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL) // Opcional: para que si count es null no aparezca en los endpoints que devuelven un único objeto
@JsonPropertyOrder({ "error", "message", "count", "path", "timestamp", "data" })
public class ApiResponse<T> {
    private boolean error;
    private String message;
    private Integer count; // <--- Nuevo campo para el recuento
    private String path;
    private LocalDateTime timestamp;
    private T data;

    // Constructor para éxito (sin count explícito, por si devuelves un objeto único)
    public static <T> ApiResponse<T> success(T data, String message, String path) {
        ApiResponse<T> response = new ApiResponse<>();
        response.setError(false);
        response.setMessage(message);
        response.setPath(path);
        response.setTimestamp(LocalDateTime.now());
        response.setData(data);

        // Si el dato devuelto es una lista o colección, podemos autocalcular el count automáticamente
        if (data instanceof java.util.Collection) {
            response.setCount(((java.util.Collection<?>) data).size());
        }

        return response;
    }

    // Constructor específico para éxito cuando quieras pasar el count a mano (o con listas)
    public static <T> ApiResponse<T> success(T data, Integer count, String message, String path) {
        ApiResponse<T> response = new ApiResponse<>();
        response.setError(false);
        response.setMessage(message);
        response.setCount(count);
        response.setPath(path);
        response.setTimestamp(LocalDateTime.now());
        response.setData(data);
        return response;
    }

    // Constructor para error
    public static <T> ApiResponse<T> error(String message, String path) {
        ApiResponse<T> response = new ApiResponse<>();
        response.setError(true);
        response.setMessage(message);
        response.setPath(path);
        response.setTimestamp(LocalDateTime.now());
        response.setData(null);
        return response;
    }
}