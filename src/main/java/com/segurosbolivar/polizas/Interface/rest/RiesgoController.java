// RiesgoController.java
package com.segurosbolivar.polizas.Interface.rest;

import com.segurosbolivar.polizas.application.dto.response.RiesgoResponse;
import com.segurosbolivar.polizas.application.service.RiesgoApplicationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/riesgos")
@RequiredArgsConstructor
@Tag(name = "Riesgos", description = "API de gestión de riesgos individuales")
public class RiesgoController {

    private final RiesgoApplicationService riesgoService;

    @PostMapping("/{id}/cancelar")
    @Operation(summary = "Cancelar riesgo", description = "Cancela un riesgo individual por su ID")
    public ResponseEntity<RiesgoResponse> cancelarRiesgo(
            @Parameter(description = "ID del riesgo")
            @PathVariable Long id) {

        RiesgoResponse cancelado = riesgoService.cancelarRiesgo(id);
        return ResponseEntity.ok(cancelado);
    }
}