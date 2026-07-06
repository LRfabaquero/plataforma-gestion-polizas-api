// RiesgoResponse.java
package com.segurosbolivar.polizas.application.dto.response;

import com.segurosbolivar.polizas.domain.model.EstadoRiesgo;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RiesgoResponse {

    private Long idRiesgo;
    private Long polizaId;
    private EstadoRiesgo estado;
    private String direccionInmueble;
    private String nombreArrendatario;
    private String documentoArrendatario;
    private String arrendadorNombre;
    private String arrendadorDocumento;
    private BigDecimal valorCanonAsignado;
    private LocalDate fechaInicioCobertura;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}