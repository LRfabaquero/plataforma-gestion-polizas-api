// Poliza.java
package com.segurosbolivar.polizas.domain.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "POLIZAS")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = "riesgos")
public class Poliza {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id_Poliza")
    private Long idPoliza;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo", nullable = false, length = 20)
    private TipoPoliza tipo;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false, length = 20)
    private EstadoPoliza estado;

    @Column(name = "fecha_inicio", nullable = false)
    private LocalDate fechaInicio;

    @Column(name = "fecha_fin", nullable = false)
    private LocalDate fechaFin;

    @Column(name = "canon_mensual", nullable = false, precision = 15, scale = 2)
    private BigDecimal canonMensual;

    @Column(name = "prima", nullable = false, precision = 15, scale = 2)
    private BigDecimal prima;

    @Column(name = "meses_vigencia", nullable = false)
    private Integer mesesVigencia;

    @Column(name = "tomador_nombre", nullable = false, length = 200)
    private String tomadorNombre;

    @Column(name = "tomador_documento", nullable = false, length = 20)
    private String tomadorDocumento;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "poliza", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Riesgo> riesgos = new ArrayList<>();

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
     * Método de dominio: Agrega un riesgo validando reglas de negocio.
     * Individual: máximo 1 riesgo.
     * Colectiva: N riesgos permitidos.
     */
    public void agregarRiesgo(Riesgo riesgo) {
        if (this.tipo == TipoPoliza.INDIVIDUAL && !this.riesgos.isEmpty()) {
            throw new com.segurosbolivar.polizas.domain.exception.ReglaNegocioException(
                    "POLIZA_INDIVIDUAL_UN_SOLO_RIESGO",
                    String.format("Póliza individual Id_Poliza=%d ya tiene un riesgo asignado", this.idPoliza)
            );
        }
        this.riesgos.add(riesgo);
        riesgo.setPoliza(this);
    }

    /**
     * Método de dominio: Cancela la póliza y todos sus riesgos en cascada.
     */
    public void cancelar() {
        if (this.estado == EstadoPoliza.CANCELADA) {
            throw new com.segurosbolivar.polizas.domain.exception.ReglaNegocioException(
                    "POLIZA_YA_CANCELADA",
                    "La póliza ya se encuentra cancelada"
            );
        }
        this.estado = EstadoPoliza.CANCELADA;
        this.riesgos.forEach(riesgo -> riesgo.setEstado(EstadoRiesgo.CANCELADO));
    }

    /**
     * Método de dominio: Renueva la póliza ajustando canon por IPC.
     */
    public void renovar(BigDecimal ipcPorcentaje) {
        if (this.estado == EstadoPoliza.CANCELADA) {
            throw new com.segurosbolivar.polizas.domain.exception.ReglaNegocioException(
                    "POLIZA_CANCELADA_NO_RENOVABLE",
                    "No se puede renovar una póliza cancelada"
            );
        }

        // Calcular nuevo canon con IPC
        BigDecimal factorIPC = BigDecimal.ONE.add(ipcPorcentaje.divide(BigDecimal.valueOf(100)));
        this.canonMensual = this.canonMensual.multiply(factorIPC).setScale(2, java.math.RoundingMode.HALF_UP);

        // Recalcular prima (canon * meses vigencia)
        this.prima = this.canonMensual.multiply(BigDecimal.valueOf(this.mesesVigencia));

        // Actualizar período de vigencia
        this.fechaInicio = this.fechaFin.plusDays(1);
        this.fechaFin = this.fechaInicio.plusMonths(this.mesesVigencia);

        // Cambiar estado
        this.estado = EstadoPoliza.RENOVADA;
    }
}