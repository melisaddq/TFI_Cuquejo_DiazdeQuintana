package ar.edu.utn.tupad.sigcoin.domain.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

// Valores por defecto de la inmobiliaria. Tiene una sola fila (id = 1), que se carga en data.sql
@Entity
@Table(name = "configuracion_inmobiliaria")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ConfiguracionInmobiliariaEntity {

    // Sin @GeneratedValue: el id es siempre 1
    @Id
    private Long id;

    // Porcentaje de comisión que se precarga en cada contrato nuevo
    @Column(name = "comision_por_defecto", nullable = false, precision = 7, scale = 4)
    private BigDecimal comisionPorDefecto;

    // Porcentaje de interés diario por mora que se precarga en cada contrato nuevo
    @Column(name = "interes_mora_diario_por_defecto", nullable = false, precision = 7, scale = 4)
    private BigDecimal interesMoraDiarioPorDefecto;
}