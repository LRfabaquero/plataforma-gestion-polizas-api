package com.segurosbolivar.polizas.infrastructure.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {

        // Nombre del esquema de seguridad (debe coincidir en SecurityRequirement y SecurityScheme)
        final String securitySchemeName = "ApiKey";

        return new OpenAPI()
                // Información de la API
                .info(new Info()
                        .title("API de Gestión de Pólizas - Seguros Bolívar")
                        .description("Sistema de gestión de pólizas de arrendamiento (Individuales y Colectivas).\n\n" +
                                "**Seguridad**: Todas las peticiones requieren el header `x-api-key: 123456`\n\n" +
                                "**Datos de prueba**:\n" +
                                "- Póliza Individual ID 1 (1 riesgo)\n" +
                                "- Póliza Colectiva ID 2 (2 riesgos)")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Seguros Bolívar - Prueba Técnica")
                                .email("desarrollador@segurosbolivar.com"))
                        .license(new License()
                                .name("Prueba Técnica")
                                .url("https://www.segurosbolivar.com")))

                // Configuración de seguridad: API Key en Header
                .addSecurityItem(new SecurityRequirement().addList(securitySchemeName))
                .components(new Components()
                        .addSecuritySchemes(securitySchemeName, new SecurityScheme()
                                .name("x-api-key")           // Nombre del header
                                .type(SecurityScheme.Type.APIKEY)
                                .in(SecurityScheme.In.HEADER)
                                .description("Ingrese la API Key para autenticarse. Valor: **123456**")
                        ));
    }
}