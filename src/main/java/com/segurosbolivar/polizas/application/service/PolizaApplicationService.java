// PolizaApplicationService.java
package com.segurosbolivar.polizas.application.service;

import com.segurosbolivar.polizas.application.dto.response.PolizaResponse;
import com.segurosbolivar.polizas.application.port.PolizaRepository;
import com.segurosbolivar.polizas.domain.exception.RecursoNoEncontradoException;
import com.segurosbolivar.polizas.domain.model.EstadoPoliza;
import com.segurosbolivar.polizas.domain.model.Poliza;
import com.segurosbolivar.polizas.domain.model.TipoPoliza;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class PolizaApplicationService {

    private final PolizaRepository polizaRepository;
    private final CoreIntegrationService coreIntegrationService;
    private final NotificacionService notificacionService;

    @Value("${app.ipc.porcentaje}")
    private BigDecimal ipcPorcentaje;

    /**
     * Lista pólizas filtradas por tipo y/o estado.
     */
    @Transactional(readOnly = true)
    public List<PolizaResponse> listarPolizas(TipoPoliza tipo, EstadoPoliza estado) {
        log.debug("Listando pólizas - tipo: {}, estado: {}", tipo, estado);

        List<Poliza> polizas;

        if (tipo != null && estado != null) {
            polizas = polizaRepository.findByTipoAndEstado(tipo, estado);
        } else if (tipo != null) {
            polizas = polizaRepository.findByTipo(tipo);
        } else if (estado != null) {
            polizas = polizaRepository.findByEstado(estado);
        } else {
            polizas = polizaRepository.findAll();
        }

        return polizas.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    /**
     * Obtiene los riesgos de una póliza.
     */
    @Transactional(readOnly = true)
    public List<PolizaResponse> obtenerRiesgosDePoliza(Long polizaId) {
        Poliza poliza = polizaRepository.findById(polizaId)
                .orElseThrow(() -> new RecursoNoEncontradoException("Póliza", polizaId));

        return List.of(toResponse(poliza));
    }

    /**
     * Renueva una póliza: ajusta canon por IPC, recalcula prima, cambia estado.
     */
    public PolizaResponse renovarPoliza(Long polizaId) {
        log.info("Renovando póliza ID: {}", polizaId);

        Poliza poliza = polizaRepository.findById(polizaId)
                .orElseThrow(() -> new RecursoNoEncontradoException("Póliza", polizaId));

        // Delegar al dominio la lógica de renovación
        poliza.renovar(ipcPorcentaje);

        // Persistir
        poliza = polizaRepository.save(poliza);

        // Integrar con CORE (degradación graceful)
        coreIntegrationService.notificarActualizacion(polizaId, "RENOVACION");

        // Notificar asíncronamente
        notificacionService.notificarRenovacion(poliza);

        log.info("Póliza {} renovada exitosamente. Nueva prima: {}", polizaId, poliza.getPrima());

        return toResponse(poliza);
    }

    /**
     * Cancela una póliza y todos sus riesgos en cascada.
     */
    public PolizaResponse cancelarPoliza(Long polizaId) {
        log.info("Cancelando póliza ID: {}", polizaId);

        Poliza poliza = polizaRepository.findById(polizaId)
                .orElseThrow(() -> new RecursoNoEncontradoException("Póliza", polizaId));

        // Delegar al dominio la lógica de cancelación (incluye riesgos)
        poliza.cancelar();

        // Persistir
        poliza = polizaRepository.save(poliza);

        // Integrar con CORE
        coreIntegrationService.notificarActualizacion(polizaId, "CANCELACION");

        // Notificar
        notificacionService.notificarCancelacion(poliza);

        log.info("Póliza {} cancelada exitosamente", polizaId);

        return toResponse(poliza);
    }

    /**
     * Convierte entidad Poliza a DTO PolizaResponse.
     */
    private PolizaResponse toResponse(Poliza poliza) {
        return PolizaResponse.builder()
                .idPoliza(poliza.getIdPoliza())
                .tipo(poliza.getTipo())
                .estado(poliza.getEstado())
                .fechaInicio(poliza.getFechaInicio())
                .fechaFin(poliza.getFechaFin())
                .canonMensual(poliza.getCanonMensual())
                .prima(poliza.getPrima())
                .mesesVigencia(poliza.getMesesVigencia())
                .tomadorNombre(poliza.getTomadorNombre())
                .tomadorDocumento(poliza.getTomadorDocumento())
                .createdAt(poliza.getCreatedAt())
                .updatedAt(poliza.getUpdatedAt())
                .cantidadRiesgos(poliza.getRiesgos().size())
                .build();
    }
}