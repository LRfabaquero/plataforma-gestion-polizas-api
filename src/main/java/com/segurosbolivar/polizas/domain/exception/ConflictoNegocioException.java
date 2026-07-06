// ConflictoNegocioException.java
package com.segurosbolivar.polizas.domain.exception;

import lombok.Getter;

@Getter
public class ConflictoNegocioException extends RuntimeException {

    private final String codigo;

    public ConflictoNegocioException(String codigo, String mensaje) {
        super(mensaje);
        this.codigo = codigo;
    }
}