// NotificacionService.java
package com.segurosbolivar.polizas.application.service;

import com.segurosbolivar.polizas.domain.model.Poliza;
import com.segurosbolivar.polizas.domain.model.Riesgo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

/**
 * Servicio de notificaciones.
 * En desarrollo, solo registra logs simulando envío de emails/SMS.
 * En producción, se integraría con servicios de mensajería reales.
 */
@Slf4j
@Service
public class NotificacionService {

    @Async
    public void notificarRenovacion(Poliza poliza) {
        log.info("═══════════════════════════════════════════");
        log.info("📧 SIMULACIÓN EMAIL - RENOVACIÓN DE PÓLIZA");
        log.info("Para: {}", poliza.getTomadorNombre());
        log.info("Asunto: Su póliza #{} ha sido renovada", poliza.getIdPoliza());
        log.info("Nuevo canon mensual: ${}", poliza.getCanonMensual());
        log.info("Nueva prima total: ${}", poliza.getPrima());
        log.info("Nueva vigencia: {} a {}", poliza.getFechaInicio(), poliza.getFechaFin());
        log.info("═══════════════════════════════════════════");
    }

    @Async
    public void notificarCancelacion(Poliza poliza) {
        log.info("═══════════════════════════════════════════");
        log.info("📧 SIMULACIÓN EMAIL - CANCELACIÓN DE PÓLIZA");
        log.info("Para: {}", poliza.getTomadorNombre());
        log.info("Asunto: Su póliza #{} ha sido cancelada", poliza.getIdPoliza());
        log.info("Se cancelaron {} riesgos asociados", poliza.getRiesgos().size());
        log.info("═══════════════════════════════════════════");
    }

    @Async
    public void notificarAgregarRiesgo(Riesgo riesgo) {
        log.info("═══════════════════════════════════════════");
        log.info("📧 SIMULACIÓN EMAIL - NUEVO RIESGO AGREGADO");
        log.info("Para: {}", riesgo.getPoliza().getTomadorNombre());
        log.info("Asunto: Nuevo riesgo agregado a póliza #{}", riesgo.getPoliza().getIdPoliza());
        log.info("Inmueble: {}", riesgo.getDireccionInmueble());
        log.info("Arrendatario: {}", riesgo.getNombreArrendatario());
        log.info("═══════════════════════════════════════════");
    }
}