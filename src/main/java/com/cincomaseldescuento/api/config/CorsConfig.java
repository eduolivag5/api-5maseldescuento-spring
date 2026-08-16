package com.cincomaseldescuento.api.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

@Configuration
public class CorsConfig {

    @Bean
    public CorsFilter corsFilter() {
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        CorsConfiguration config = new CorsConfiguration();

        // Permite credenciales (cookies, cabeceras de autorización, etc.)
        config.setAllowCredentials(true);

        // Permite peticiones desde cualquier origen ("*")
        config.addAllowedOriginPattern("*");

        // Permite todas las cabeceras HTTP (Content-Type, Authorization, etc.)
        config.addAllowedHeader("*");

        // Permite todos los métodos HTTP (GET, POST, PUT, DELETE, OPTIONS, etc.)
        config.addAllowedMethod("*");

        source.registerCorsConfiguration("/**", config);
        return new CorsFilter(source);
    }
}