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
@Table(name = "ajuste_contrato")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AjusteContratoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "contrato_id", nullable = false)
    private ContratoEntity contratoEntity;

    // Valores del índice usados en la cuenta: nuevo / anterior.
    // Quedan en null si el ajuste es por acuerdo con el propietario
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "valor_indice_anterior_id")
    private ValorIndiceEntity valorIndiceAnterior;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "valor_indice_nuevo_id")
    private ValorIndiceEntity valorIndiceNuevo;

    @Column(name = "fecha_aplicacion", nullable = false)
    private LocalDate fechaAplicacion;

    @Column(name = "importe_anterior", nullable = false)
    private BigDecimal importeAnterior;

    @Column(nullable = false, precision = 9 , scale = 4)
    private BigDecimal porcentaje;

    @Column(name = "nuevo_importe", nullable = false)
    private BigDecimal nuevoImporte;

    // true si se calculó con un índice estimado o se mantuvo el importe porque el índice no había salido
    @Column(nullable = false)
    private Boolean provisorio;

    // Cuando sale el índice real, el ajuste definitivo apunta al provisorio que reemplaza
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ajuste_reemplazado_id")
    private AjusteContratoEntity ajusteReemplazado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "registrado_por")
    private UsuarioEntity registradoPor;

    @Column(name = "creado_en", nullable = false, updatable = false)
    private LocalDateTime creadoEn;

    @PrePersist
    protected void onCreate() {
        this.creadoEn = LocalDateTime.now();
    }
}