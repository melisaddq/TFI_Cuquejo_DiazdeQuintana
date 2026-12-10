package ar.edu.utn.tupad.sigcoin.domain.entities;

import ar.edu.utn.tupad.sigcoin.domain.enums.EstadoContrato;
import ar.edu.utn.tupad.sigcoin.domain.enums.Moneda;
import ar.edu.utn.tupad.sigcoin.domain.enums.ParteRescision;
import ar.edu.utn.tupad.sigcoin.domain.enums.TipoAjuste;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Table(name = "contrato")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ContratoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "inmueble_id", nullable = false)
    private InmuebleEntity inmuebleEntity;

    @ManyToMany
    @JoinTable(name = "contrato_inquilino", joinColumns = @JoinColumn(name = "contrato_id"), inverseJoinColumns = @JoinColumn(name = "persona_id"))
    private Set<PersonaEntity> inquilinos;

    @ManyToMany
    @JoinTable(name = "contrato_garante", joinColumns = @JoinColumn(name = "contrato_id"), inverseJoinColumns = @JoinColumn(name = "persona_id"))
    private Set<PersonaEntity> garantes;

    @Column(name = "fecha_inicio", nullable = false)
    private LocalDate fechaInicio;

    @Column(name = "fecha_fin", nullable = false)
    private LocalDate fechaFin;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Moneda moneda;

    @Column(name = "importe_inicial", nullable = false)
    private BigDecimal importeInicial;

    @Column(name = "importe_vigente", nullable = false)
    private BigDecimal importeVigente;

    // ---------- Ajuste ----------

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_ajuste", nullable = false)
    private TipoAjuste tipoAjuste;

    // Solo si tipoAjuste = POR_INDICE
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tipo_indice_id")
    private TipoIndiceEntity tipoIndiceEntity;

    // Solo si tipoAjuste = ACUERDO_PROPIETARIO
    @Column(name = "porcentaje_acuerdo", precision = 7, scale = 4)
    private BigDecimal porcentajeAcuerdo;

    // Cada cuántos meses ajusta (null si es SIN_AJUSTE)
    @Column(name = "periodicidad_meses")
    private Integer periodicidadMeses;

    @Column(name = "fecha_proximo_ajuste")
    private LocalDate fechaProximoAjuste;

    // ---------- Condiciones comerciales ----------

    // Se precargan desde ConfiguracionInmobiliaria y se pueden modificar por contrato
    @Column(name = "comision_porcentaje", nullable = false, precision = 7, scale = 4)
    private BigDecimal comisionPorcentaje;

    @Column(name = "interes_mora_diario", nullable = false, precision = 7, scale = 4)
    private BigDecimal interesMoraDiario;

    // ---------- Estado y rescisión ----------

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoContrato estado;

    @Column(name = "fecha_rescision")
    private LocalDate fechaRescision;

    @Enumerated(EnumType.STRING)
    @Column(name = "rescindido_por")
    private ParteRescision rescindidoPor;

    @Column(name = "motivo_rescision")
    private String motivoRescision;

    // Opcional: no siempre se aplica multa
    @Column
    private BigDecimal multa;

    @Column(name = "creado_en", nullable = false, updatable = false)
    private LocalDateTime creadoEn;

    @PrePersist
    protected void onCreate() {
        this.creadoEn = LocalDateTime.now();
    }

    // El cálculo del nuevo importe lo hace el service de ajustes,
    // porque depende del tipo (ICL: cociente de valores; acuerdo: porcentaje fijo)
    public void aplicarAjuste(BigDecimal nuevoImporte) {
        this.importeVigente = nuevoImporte;
    }
}
