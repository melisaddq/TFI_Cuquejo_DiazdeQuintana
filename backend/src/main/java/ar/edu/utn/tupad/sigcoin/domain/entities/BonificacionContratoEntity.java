package ar.edu.utn.tupad.sigcoin.domain.entities;

import ar.edu.utn.tupad.sigcoin.domain.enums.TipoBonificacion;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

// Rebaja o suba acordada entre las partes. Se aplica al liquidar, sin tocar el importe del contrato
@Entity
@Table(name = "bonificacion_contrato")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BonificacionContratoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "contrato_id", nullable = false)
    private ContratoEntity contratoEntity;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoBonificacion tipo;

    // Va uno de los dos: porcentaje o monto fijo (lo valida el service)
    @Column(precision = 7, scale = 4)
    private BigDecimal porcentaje;

    @Column
    private BigDecimal monto;

    // Primer período en que se aplica (día 1 del mes)
    @Column(nullable = false)
    private LocalDate desde;

    // Último período en que se aplica. Null = definitiva
    @Column
    private LocalDate hasta;

    @Column(nullable = false)
    private String motivo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "creado_por", nullable = false)
    private UsuarioEntity creadoPor;

    @Column(name = "creado_en", nullable = false, updatable = false)
    private LocalDateTime creadoEn;

    @PrePersist
    protected void onCreate() {
        this.creadoEn = LocalDateTime.now();
    }
}
