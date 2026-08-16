package com.cincomaseldescuento.api.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@JsonPropertyOrder({ "error", "message", "path", "timestamp", "data" })
public class ApiResponse<T> {
    private boolean error;
    private String message;
    private String path;
    private LocalDateTime timestamp;
    private T data;

    // Constructor para éxito
    public static <T> ApiResponse<T> success(T data, String message, String path) {
        ApiResponse<T> response = new ApiResponse<>();
        response.setError(false);
        response.setMessage(message);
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