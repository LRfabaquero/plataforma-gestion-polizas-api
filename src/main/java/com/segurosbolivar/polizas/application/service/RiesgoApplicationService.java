// RiesgoApplicationService.java
package com.segurosbolivar.polizas.application.service;

import com.segurosbolivar.polizas.application.dto.request.RiesgoRequest;
import com.segurosbolivar.polizas.application.dto.response.RiesgoResponse;
import com.segurosbolivar.polizas.application.port.PolizaRepository;
import com.segurosbolivar.polizas.application.port.RiesgoRepository;
import com.segurosbolivar.polizas.domain.exception.ConflictoNegocioException;
import com.segurosbolivar.polizas.domain.exception.RecursoNoEncontradoException;
import com.segurosbolivar.polizas.domain.model.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class RiesgoApplicationService {

    private final RiesgoRepository riesgoRepository;
    private final PolizaRepository polizaRepository;
    private final CoreIntegrationService coreIntegrationService;
    private final NotificacionService notificacionService;

    /**
     * Agrega un riesgo a una póliza (solo colectivas permiten múltiples).
     */
    public RiesgoResponse agregarRiesgo(Long polizaId, RiesgoRequest request) {
        log.info("Agregando riesgo a póliza ID: {}", polizaId);

        // 1. Obtener póliza
        Poliza poliza = polizaRepository.findById(polizaId)
                .orElseThrow(() -> new RecursoNoEncontradoException("Póliza", polizaId));

        // 2. Validar que la póliza no esté cancelada
        if (poliza.getEstado() == EstadoPoliza.CANCELADA) {
            throw new ConflictoNegocioException(
                    "POLIZA_CANCELADA",
                    "No se pueden agregar riesgos a una póliza cancelada"
            );
        }

        // 3. Validar regla de negocio: Individual = 1 riesgo máximo
        if (poliza.getTipo() == TipoPoliza.INDIVIDUAL) {
            long riesgosActivos = riesgoRepository.countByPoliza_IdPolizaAndEstado(
                    polizaId, EstadoRiesgo.ACTIVO);
            if (riesgosActivos >= 1) {
                throw new ConflictoNegocioException(
                        "LIMITE_RIESGOS_INDIVIDUAL",
                        "Las pólizas individuales solo permiten 1 riesgo activo"
                );
            }
        }

        // 4. Crear entidad Riesgo
        Riesgo riesgo = Riesgo.builder()
                .poliza(poliza)
                .estado(EstadoRiesgo.ACTIVO)
                .direccionInmueble(request.getDireccionInmueble())
                .nombreArrendatario(request.getNombreArrendatario())
                .documentoArrendatario(request.getDocumentoArrendatario())
                .arrendadorNombre(request.getArrendadorNombre())
                .arrendadorDocumento(request.getArrendadorDocumento())
                .valorCanonAsignado(request.getValorCanonAsignado())
                .fechaInicioCobertura(request.getFechaInicioCobertura())
                .build();

        // 5. Delegar al dominio para validaciones adicionales
        poliza.agregarRiesgo(riesgo);

        // 6. Persistir
        riesgo = riesgoRepository.save(riesgo);

        // 7. Integrar con CORE
        coreIntegrationService.notificarActualizacion(polizaId, "AGREGAR_RIESGO");

        // 8. Notificar
        notificacionService.notificarAgregarRiesgo(riesgo);

        log.info("Riesgo ID: {} agregado exitosamente a póliza ID: {}", riesgo.getIdRiesgo(), polizaId);

        return toResponse(riesgo);
    }

    /**
     * Cancela un riesgo individual.
     */
    public RiesgoResponse cancelarRiesgo(Long riesgoId) {
        log.info("Cancelando riesgo ID: {}", riesgoId);

        Riesgo riesgo = riesgoRepository.findById(riesgoId)
                .orElseThrow(() -> new RecursoNoEncontradoException("Riesgo", riesgoId));

        // Delegar al dominio
        riesgo.cancelar();

        // Persistir
        riesgo = riesgoRepository.save(riesgo);

        // Integrar con CORE
        coreIntegrationService.notificarActualizacion(riesgo.getPoliza().getIdPoliza(), "CANCELAR_RIESGO");

        log.info("Riesgo ID: {} cancelado exitosamente", riesgoId);

        return toResponse(riesgo);
    }

    /**
     * Obtiene todos los riesgos de una póliza.
     */
    @Transactional(readOnly = true)
    public List<RiesgoResponse> obtenerRiesgos(Long polizaId) {
        log.debug("Obteniendo riesgos de póliza ID: {}", polizaId);

        // Verificar que la póliza existe
        polizaRepository.findById(polizaId)
                .orElseThrow(() -> new RecursoNoEncontradoException("Póliza", polizaId));

        List<Riesgo> riesgos = riesgoRepository.findByPoliza_IdPoliza(polizaId);

        return riesgos.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    private RiesgoResponse toResponse(Riesgo riesgo) {
        return RiesgoResponse.builder()
                .idRiesgo(riesgo.getIdRiesgo())
                .polizaId(riesgo.getPoliza().getIdPoliza())
                .estado(riesgo.getEstado())
                .direccionInmueble(riesgo.getDireccionInmueble())
                .nombreArrendatario(riesgo.getNombreArrendatario())
                .documentoArrendatario(riesgo.getDocumentoArrendatario())
                .arrendadorNombre(riesgo.getArrendadorNombre())
                .arrendadorDocumento(riesgo.getArrendadorDocumento())
                .valorCanonAsignado(riesgo.getValorCanonAsignado())
                .fechaInicioCobertura(riesgo.getFechaInicioCobertura())
                .createdAt(riesgo.getCreatedAt())
                .updatedAt(riesgo.getUpdatedAt())
                .build();
    }
}