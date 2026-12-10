package ar.edu.utn.tupad.sigcoin.domain.entities;

import ar.edu.utn.tupad.sigcoin.domain.enums.FuenteIndice;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "valor_indice",
        uniqueConstraints = @UniqueConstraint(columnNames = {"tipo_indice_id", "fecha"}))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ValorIndiceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tipo_indice_id", nullable = false)
    private TipoIndiceEntity tipoIndiceEntity;

    // Índices diarios (ICL): un valor por día. Mensuales (IPC): siempre el día 1 del mes
    @Column(nullable = false)
    private LocalDate fecha;

    // Valor en crudo del índice, no el porcentaje: el porcentaje lo calcula la aplicación
    @Column(nullable = false, precision = 18, scale = 6)
    private BigDecimal valor;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private FuenteIndice fuente;

    @Column(name = "cargado_en", nullable = false, updatable = false)
    private LocalDateTime cargadoEn;

    @PrePersist
    protected void onCreate() {
        this.cargadoEn = LocalDateTime.now();
    }
}
