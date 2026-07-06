// PolizaController.java
package com.segurosbolivar.polizas.Interface.rest;

import com.segurosbolivar.polizas.application.dto.response.PolizaResponse;
import com.segurosbolivar.polizas.application.dto.response.RiesgoResponse;
import com.segurosbolivar.polizas.application.service.PolizaApplicationService;
import com.segurosbolivar.polizas.application.service.RiesgoApplicationService;
import com.segurosbolivar.polizas.domain.model.EstadoPoliza;
import com.segurosbolivar.polizas.domain.model.TipoPoliza;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/polizas")
@RequiredArgsConstructor
@Tag(name = "Pólizas", description = "API de gestión de pólizas de arrendamiento")
public class PolizaController {

    private final PolizaApplicationService polizaService;
    private final RiesgoApplicationService riesgoService;

    @GetMapping
    @Operation(summary = "Listar pólizas", description = "Lista pólizas filtradas por tipo y/o estado")
    public ResponseEntity<List<PolizaResponse>> listarPolizas(
            @Parameter(description = "Tipo de póliza")
            @RequestParam(required = false) TipoPoliza tipo,
            @Parameter(description = "Estado de la póliza")
            @RequestParam(required = false) EstadoPoliza estado) {

        List<PolizaResponse> polizas = polizaService.listarPolizas(tipo, estado);
        return ResponseEntity.ok(polizas);
    }

    @GetMapping("/{id}/riesgos")
    @Operation(summary = "Obtener riesgos de una póliza", description = "Lista todos los riesgos asociados a una póliza")
    public ResponseEntity<List<RiesgoResponse>> obtenerRiesgos(
            @Parameter(description = "ID de la póliza")
            @PathVariable Long id) {

        List<RiesgoResponse> riesgos = riesgoService.obtenerRiesgos(id);
        return ResponseEntity.ok(riesgos);
    }

    @PostMapping("/{id}/renovar")
    @Operation(summary = "Renovar póliza", description = "Renueva la póliza aplicando incremento IPC")
    public ResponseEntity<PolizaResponse> renovarPoliza(
            @Parameter(description = "ID de la póliza")
            @PathVariable Long id) {

        PolizaResponse renovada = polizaService.renovarPoliza(id);
        return ResponseEntity.ok(renovada);
    }

    @PostMapping("/{id}/cancelar")
    @Operation(summary = "Cancelar póliza", description = "Cancela la póliza y todos sus riesgos en cascada")
    public ResponseEntity<PolizaResponse> cancelarPoliza(
            @Parameter(description = "ID de la póliza")
            @PathVariable Long id) {

        PolizaResponse cancelada = polizaService.cancelarPoliza(id);
        return ResponseEntity.ok(cancelada);
    }

    @PostMapping("/{id}/riesgos")
    @Operation(summary = "Agregar riesgo a póliza", description = "Agrega un riesgo. Individual: máx 1. Colectiva: N riesgos")
    public ResponseEntity<RiesgoResponse> agregarRiesgo(
            @Parameter(description = "ID de la póliza")
            @PathVariable Long id,
            @Valid @RequestBody com.segurosbolivar.polizas.application.dto.request.RiesgoRequest request) {

        RiesgoResponse riesgo = riesgoService.agregarRiesgo(id, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(riesgo);
    }
}