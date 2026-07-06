// DataInitializer.java
package com.segurosbolivar.polizas.infrastructure.config;

import com.segurosbolivar.polizas.application.port.PolizaRepository;
import com.segurosbolivar.polizas.application.port.RiesgoRepository;
import com.segurosbolivar.polizas.domain.model.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final PolizaRepository polizaRepository;
    private final RiesgoRepository riesgoRepository;

    @Override
    public void run(String... args) {
        if (polizaRepository.count() > 0) {
            log.info("Datos de prueba ya existen. Saltando inicialización.");
            return;
        }

        log.info("═══════════════════════════════════════════");
        log.info("Inicializando datos de prueba...");

        // Póliza Individual
        Poliza individual = Poliza.builder()
                .tipo(TipoPoliza.INDIVIDUAL)
                .estado(EstadoPoliza.VIGENTE)
                .fechaInicio(LocalDate.of(2026, 1, 1))
                .fechaFin(LocalDate.of(2026, 12, 31))
                .canonMensual(new BigDecimal("1500000"))
                .prima(new BigDecimal("18000000"))
                .mesesVigencia(12)
                .tomadorNombre("Juan Pérez")
                .tomadorDocumento("12345678")
                .build();

        individual = polizaRepository.save(individual);

        Riesgo riesgoIndividual = Riesgo.builder()
                .poliza(individual)
                .estado(EstadoRiesgo.ACTIVO)
                .direccionInmueble("Calle 100 #15-30, Bogotá")
                .nombreArrendatario("Juan Pérez")
                .documentoArrendatario("12345678")
                .arrendadorNombre("María Gómez")
                .arrendadorDocumento("87654321")
                .valorCanonAsignado(new BigDecimal("1500000"))
                .fechaInicioCobertura(LocalDate.of(2026, 1, 1))
                .build();

        riesgoRepository.save(riesgoIndividual);
        log.info("Póliza Individual creada - ID: {}", individual.getIdPoliza());

        // Póliza Colectiva
        Poliza colectiva = Poliza.builder()
                .tipo(TipoPoliza.COLECTIVA)
                .estado(EstadoPoliza.VIGENTE)
                .fechaInicio(LocalDate.of(2026, 3, 1))
                .fechaFin(LocalDate.of(2027, 2, 28))
                .canonMensual(new BigDecimal("5000000"))
                .prima(new BigDecimal("60000000"))
                .mesesVigencia(12)
                .tomadorNombre("Inmobiliaria Tech S.A.")
                .tomadorDocumento("900123456")
                .build();

        colectiva = polizaRepository.save(colectiva);

        // Riesgo 1
        Riesgo riesgo1 = Riesgo.builder()
                .poliza(colectiva)
                .estado(EstadoRiesgo.ACTIVO)
                .direccionInmueble("Carrera 7 #72-41, Bogotá")
                .nombreArrendatario("Pedro Ramírez")
                .documentoArrendatario("11122233")
                .arrendadorNombre("Lucía Fernández")
                .arrendadorDocumento("33222111")
                .valorCanonAsignado(new BigDecimal("2000000"))
                .fechaInicioCobertura(LocalDate.of(2026, 3, 1))
                .build();
        riesgoRepository.save(riesgo1);

        // Riesgo 2
        Riesgo riesgo2 = Riesgo.builder()
                .poliza(colectiva)
                .estado(EstadoRiesgo.ACTIVO)
                .direccionInmueble("Avenida 19 #100-50, Bogotá")
                .nombreArrendatario("Ana Martínez")
                .documentoArrendatario("44455566")
                .arrendadorNombre("Carlos Ruiz")
                .arrendadorDocumento("66555444")
                .valorCanonAsignado(new BigDecimal("3000000"))
                .fechaInicioCobertura(LocalDate.of(2026, 3, 1))
                .build();
        riesgoRepository.save(riesgo2);

        log.info("Póliza Colectiva creada - ID: {} con 2 riesgos", colectiva.getIdPoliza());
        log.info("═══════════════════════════════════════════");
        log.info("Datos de prueba listos:");
        log.info("  - Póliza Individual ID: {} (1 riesgo)", individual.getIdPoliza());
        log.info("  - Póliza Colectiva ID: {} (2 riesgos)", colectiva.getIdPoliza());
        log.info("═══════════════════════════════════════════");
    }
}