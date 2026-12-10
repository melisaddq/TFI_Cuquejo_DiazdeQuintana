package ar.edu.utn.tupad.sigcoin.domain.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "cierre_caja",
        uniqueConstraints = @UniqueConstraint(columnNames = {"caja_id", "fecha"}))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CierreCajaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "caja_id", nullable = false)
    private CajaEntity cajaEntity;

    @Column(nullable = false)
    private LocalDate fecha;

    @Column(name = "saldo_calculado", nullable = false)
    private BigDecimal saldoCalculado;

    @Column(name = "saldo_contado", nullable = false)
    private BigDecimal saldoContado;

    @Column(nullable = false)
    private BigDecimal diferencia;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cerrado_por", nullable = false)
    private UsuarioEntity cerradoPor;

    @Column(name = "cerrado_en", nullable = false, updatable = false)
    private LocalDateTime cerradoEn;

    @PrePersist
    protected void onCreate() {
        this.cerradoEn = LocalDateTime.now();
    }
}