// PolizaResponse.java
package com.segurosbolivar.polizas.application.dto.response;

import com.segurosbolivar.polizas.domain.model.EstadoPoliza;
import com.segurosbolivar.polizas.domain.model.TipoPoliza;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PolizaResponse {

    private Long idPoliza;
    private TipoPoliza tipo;
    private EstadoPoliza estado;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private BigDecimal canonMensual;
    private BigDecimal prima;
    private Integer mesesVigencia;
    private String tomadorNombre;
    private String tomadorDocumento;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Integer cantidadRiesgos;
}