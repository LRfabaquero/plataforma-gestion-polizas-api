// RiesgoRequest.java
package com.segurosbolivar.polizas.application.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RiesgoRequest {

    @NotBlank(message = "La dirección del inmueble es obligatoria")
    @Size(max = 500, message = "La dirección no puede exceder 500 caracteres")
    private String direccionInmueble;

    @NotBlank(message = "El nombre del arrendatario es obligatorio")
    @Size(max = 200, message = "El nombre no puede exceder 200 caracteres")
    private String nombreArrendatario;

    @NotBlank(message = "El documento del arrendatario es obligatorio")
    @Size(max = 20, message = "El documento no puede exceder 20 caracteres")
    private String documentoArrendatario;

    @NotBlank(message = "El nombre del arrendador es obligatorio")
    @Size(max = 200, message = "El nombre del arrendador no puede exceder 200 caracteres")
    private String arrendadorNombre;

    @NotBlank(message = "El documento del arrendador es obligatorio")
    @Size(max = 20, message = "El documento no puede exceder 20 caracteres")
    private String arrendadorDocumento;

    @NotNull(message = "El valor del canon es obligatorio")
    @DecimalMin(value = "0.01", message = "El canon debe ser mayor a 0")
    private BigDecimal valorCanonAsignado;

    @NotNull(message = "La fecha de inicio de cobertura es obligatoria")
    private LocalDate fechaInicioCobertura;
}