// ErrorResponse.java
package com.segurosbolivar.polizas.application.dto.response;

import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ErrorResponse {

    private int status;
    private String error;
    private String codigo;
    private String mensaje;
    private LocalDateTime timestamp;
    private List<String> detalles;
}