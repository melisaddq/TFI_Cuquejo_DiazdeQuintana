package ar.edu.utn.tupad.sigcoin.domain.entities;

import ar.edu.utn.tupad.sigcoin.domain.enums.TipoConcepto;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

// Cada línea de una liquidación: alquiler, bonificación, diferencia de ajuste, multa, etc.
@Entity
@Table(name = "concepto_liquidacion")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ConceptoLiquidacionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "liquidacion_id", nullable = false)
    private LiquidacionEntity liquidacionEntity;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoConcepto tipo;

    @Column(nullable = false)
    private String descripcion;

    // Negativo para rebajas
    @Column(nullable = false)
    private BigDecimal importe;
}
