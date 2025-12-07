package com.example.backend.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import java.util.List;

/**
 * Web configuration including global CORS filter configured via FRONTEND_ORIGIN env var.
 */
@Configuration
public class WebConfig {

    @Value("${frontend.origin:http://localhost:3000}")
    private String frontendOrigin;

    // PUBLIC_INTERFACE
    /**
     * Creates a CORS filter that allows requests from the configured FRONTEND_ORIGIN.
     * Methods: GET, POST, PUT, DELETE, OPTIONS
     * Headers: all; Credentials enabled.
     */
    @Bean
    public CorsFilter corsFilter() {
        CorsConfiguration config = new CorsConfiguration();
        // Origin is read from env or properties: frontend.origin
        config.setAllowedOrigins(List.of(frontendOrigin));
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        config.setAllowedHeaders(List.of("*"));
        config.setAllowCredentials(true);
        config.setMaxAge(3600L);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        // Apply to API endpoints
        source.registerCorsConfiguration("/**", config);
        return new CorsFilter(source);
    }

    // PUBLIC_INTERFACE
    /**
     * OpenAPI metadata for the application, visible at /api-docs and Swagger UI.
     */
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Todo Backend API")
                        .description("REST API for a simple Todo application")
                        .version("0.1.0")
                        .contact(new Contact().name("Todo App").email("support@example.com")))
                .externalDocs(new ExternalDocumentation()
                        .description("Swagger UI")
                        .url("/swagger-ui.html"));
    }
}
