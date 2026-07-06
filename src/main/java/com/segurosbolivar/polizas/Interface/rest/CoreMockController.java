// CoreMockController.java
package com.segurosbolivar.polizas.Interface.rest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

        import java.util.Map;

/**
 * Mock del CORE transaccional legado.
 * Simula recibir eventos de actualización del sistema de pólizas.
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/core-mock")
@Tag(name = "CORE Mock", description = "Simulador del CORE transaccional legado")
public class CoreMockController {

    @PostMapping("/evento")
    @Operation(summary = "Recibir evento", description = "Endpoint mock que simula recepción de eventos del CORE")
    public ResponseEntity<String> recibirEvento(@RequestBody Map<String, Object> evento) {
        log.info("═══════════════════════════════════════════");
        log.info("CORE MOCK - Evento recibido");
        log.info("Evento: {}", evento.get("evento"));
        log.info("Poliza ID: {}", evento.get("polizaId"));
        log.info("Timestamp: {}", evento.get("timestamp"));
        log.info("Operación registrada exitosamente (simulado)");
        log.info("═══════════════════════════════════════════");

        return ResponseEntity.ok("Evento registrado en CORE (mock)");
    }
}