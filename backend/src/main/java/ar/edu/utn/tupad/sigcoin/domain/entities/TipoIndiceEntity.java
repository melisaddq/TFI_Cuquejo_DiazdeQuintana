package ar.edu.utn.tupad.sigcoin.domain.entities;

import ar.edu.utn.tupad.sigcoin.domain.enums.Periodicidad;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "tipo_indice")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TipoIndiceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nombre;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Periodicidad periodicidad;

    // Los índices que ya no se usan (ej: Casa Propia) quedan inactivos
    @Column(nullable = false)
    private Boolean activo;

    @Column
    private String descripcion;
}
