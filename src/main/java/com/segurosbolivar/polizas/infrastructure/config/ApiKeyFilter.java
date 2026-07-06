// ApiKeyFilter.java
package com.segurosbolivar.polizas.infrastructure.config;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Slf4j
@Component
@Order(1)
public class ApiKeyFilter implements Filter {

    @Value("${app.seguridad.api-key}")
    private String apiKeyEsperada;

    private static final String API_KEY_HEADER = "x-api-key";

    @Override
    public void doFilter(ServletRequest request, ServletResponse response,
                         FilterChain chain) throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        // Permitir acceso a Swagger UI y H2 Console sin API Key
        String path = httpRequest.getRequestURI();
        if (path.contains("/swagger-ui") ||
                path.contains("/v3/api-docs") ||
                path.contains("/h2-console") ||
                path.contains("/actuator")) {
            chain.doFilter(request, response);
            return;
        }

        // Validar API Key
        String apiKey = httpRequest.getHeader(API_KEY_HEADER);

        if (apiKey == null || !apiKey.equals(apiKeyEsperada)) {
            log.warn("Acceso no autorizado - API Key inválida o ausente. Path: {}", path);
            httpResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            httpResponse.setContentType("application/json");
            httpResponse.getWriter().write(
                    "{\"error\": \"Unauthorized\", \"mensaje\": \"API Key inválida o ausente\"}");
            return;
        }

        // Agregar trace ID para trazabilidad
        String traceId = java.util.UUID.randomUUID().toString().substring(0, 8);
        org.slf4j.MDC.put("traceId", traceId);

        try {
            chain.doFilter(request, response);
        } finally {
            org.slf4j.MDC.clear();
        }
    }
}