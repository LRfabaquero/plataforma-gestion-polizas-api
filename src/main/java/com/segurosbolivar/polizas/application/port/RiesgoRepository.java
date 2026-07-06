// RiesgoRepository.java
package com.segurosbolivar.polizas.application.port;

import com.segurosbolivar.polizas.domain.model.EstadoRiesgo;
import com.segurosbolivar.polizas.domain.model.Riesgo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RiesgoRepository extends JpaRepository<Riesgo, Long> {

    /**
     * Busca todos los riesgos de una póliza específica.
     */
    List<Riesgo> findByPoliza_IdPoliza(Long polizaId);

    /**
     * Busca riesgos activos de una póliza.
     */
    List<Riesgo> findByPoliza_IdPolizaAndEstado(Long polizaId, EstadoRiesgo estado);

    /**
     * Cuenta riesgos activos de una póliza.
     */
    long countByPoliza_IdPolizaAndEstado(Long polizaId, EstadoRiesgo estado);
}