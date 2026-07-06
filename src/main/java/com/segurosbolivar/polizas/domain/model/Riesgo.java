// Riesgo.java
package com.segurosbolivar.polizas.domain.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "RIESGOS")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = "poliza")
public class Riesgo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id_Riesgo")
    private Long idRiesgo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "Id_Poliza", nullable = false)
    private Poliza poliza;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false, length = 20)
    private EstadoRiesgo estado;

    @Column(name = "direccion_inmueble", nullable = false, length = 500)
    private String direccionInmueble;

    @Column(name = "nombre_arrendatario", nullable = false, length = 200)
    private String nombreArrendatario;

    @Column(name = "documento_arrendatario", nullable = false, length = 20)
    private String documentoArrendatario;

    @Column(name = "arrendador_nombre", nullable = false, length = 200)
    private String arrendadorNombre;

    @Column(name = "arrendador_documento", nullable = false, length = 20)
    private String arrendadorDocumento;

    @Column(name = "valor_canon_asignado", nullable = false, precision = 15, scale = 2)
    private BigDecimal valorCanonAsignado;

    @Column(name = "fecha_inicio_cobertura", nullable = false)
    private LocalDate fechaInicioCobertura;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    /**
     * Método de dominio: Cancela este riesgo individual.
     */
    public void cancelar() {
        if (this.estado == EstadoRiesgo.CANCELADO) {
            throw new com.segurosbolivar.polizas.domain.exception.ReglaNegocioException(
                    "RIESGO_YA_CANCELADO",
                    "El riesgo ya se encuentra cancelado"
            );
        }
        this.estado = EstadoRiesgo.CANCELADO;
    }
}