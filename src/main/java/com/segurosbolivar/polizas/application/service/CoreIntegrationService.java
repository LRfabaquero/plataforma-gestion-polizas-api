// CoreIntegrationService.java
package com.segurosbolivar.polizas.application.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

/**
 * Servicio de integración con el CORE transaccional legado.
 * En esta implementación, es un mock que solo registra logs.
 * En producción, se conectaría al WebLogic real.
 */
@Slf4j
@Service
public class CoreIntegrationService {

    private final RestTemplate restTemplate;
    private final String coreUrl;

    public CoreIntegrationService(@Value("${app.core.url}") String coreUrl) {
        this.restTemplate = new RestTemplate();
        this.coreUrl = coreUrl;
    }

    /**
     * Notifica al CORE sobre una actualización en pólizas/riesgos.
     * Degradación graceful: si falla, solo loguea el error.
     */
    public void notificarActualizacion(Long polizaId, String evento) {
        try {
            log.info("Enviando evento al CORE - Poliza: {}, Evento: {}", polizaId, evento);

            Map<String, Object> payload = Map.of(
                    "evento", evento,
                    "polizaId", polizaId,
                    "timestamp", System.currentTimeMillis()
            );

            // En entorno de desarrollo, llamamos al mock local
            restTemplate.postForEntity(coreUrl, payload, String.class);

            log.info("CORE notificado exitosamente - Poliza: {}, Evento: {}", polizaId, evento);

        } catch (Exception e) {
            log.error("Error al notificar al CORE (degradación graceful). " +
                            "Poliza: {}, Evento: {}. Error: {}",
                    polizaId, evento, e.getMessage());
            // No relanzamos la excepción para no afectar la operación principal
        }
    }
}