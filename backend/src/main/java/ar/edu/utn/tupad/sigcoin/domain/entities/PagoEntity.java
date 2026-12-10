package ar.edu.utn.tupad.sigcoin.domain.entities;

import ar.edu.utn.tupad.sigcoin.domain.enums.MedioDePago;
import ar.edu.utn.tupad.sigcoin.domain.enums.Moneda;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

// Cada cobro (parcial o total) de una liquidación
@Entity
@Table(name = "pago")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PagoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "liquidacion_id", nullable = false)
    private LiquidacionEntity liquidacionEntity;

    @Column(nullable = false)
    private LocalDate fecha;

    @Column(nullable = false)
    private BigDecimal importe;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Moneda moneda;

    // Solo si se paga en una moneda distinta a la del contrato (ej: contrato en USD pagado en ARS)
    @Column(name = "tipo_cambio", precision = 15, scale = 4)
    private BigDecimal tipoCambio;

    @Enumerated(EnumType.STRING)
    @Column(name = "medio_pago", nullable = false)
    private MedioDePago medioPago;

    // Interés por mora: el que da la cuenta y el que realmente se cobró (editable por acuerdo)
    @Column(name = "interes_calculado")
    private BigDecimal interesCalculado;

    @Column(name = "interes_cobrado")
    private BigDecimal interesCobrado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "registrado_por", nullable = false)
    private UsuarioEntity registradoPor;

    @Column(name = "creado_en", nullable = false, updatable = false)
    private LocalDateTime creadoEn;

    @PrePersist
    protected void onCreate() {
        this.creadoEn = LocalDateTime.now();
    }
}
