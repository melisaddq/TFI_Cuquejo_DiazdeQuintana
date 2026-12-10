package ar.edu.utn.tupad.sigcoin.domain.entities;

import ar.edu.utn.tupad.sigcoin.domain.enums.EstadoLiquidacion;
import ar.edu.utn.tupad.sigcoin.domain.enums.Moneda;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

// Deuda de un contrato para un período (mes). Se compone de conceptos y se cancela con uno o más pagos
@Entity
@Table(name = "liquidacion",
        uniqueConstraints = @UniqueConstraint(columnNames = {"contrato_id", "periodo"}))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LiquidacionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "contrato_id", nullable = false)
    private ContratoEntity contratoEntity;

    // Siempre el día 1 del mes liquidado
    @Column(nullable = false)
    private LocalDate periodo;

    @Column(name = "fecha_vencimiento", nullable = false)
    private LocalDate fechaVencimiento;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Moneda moneda;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoLiquidacion estado;

    // Los conceptos se guardan y borran junto con la liquidación
    @OneToMany(mappedBy = "liquidacionEntity", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ConceptoLiquidacionEntity> conceptos = new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "liquidado_por", nullable = false)
    private UsuarioEntity liquidadoPor;

    @Column(name = "creado_en", nullable = false, updatable = false)
    private LocalDateTime creadoEn;

    @PrePersist
    protected void onCreate() {
        this.creadoEn = LocalDateTime.now();
    }

    // Agrega un concepto y le asigna esta liquidación (las dos puntas de la relación quedan sincronizadas)
    public void agregarConcepto(ConceptoLiquidacionEntity concepto) {
        concepto.setLiquidacionEntity(this);
        this.conceptos.add(concepto);
    }

    // Total adeudado = suma de todos los conceptos (las rebajas suman en negativo)
    public BigDecimal getTotal() {
        return conceptos.stream()
                .map(ConceptoLiquidacionEntity::getImporte)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
