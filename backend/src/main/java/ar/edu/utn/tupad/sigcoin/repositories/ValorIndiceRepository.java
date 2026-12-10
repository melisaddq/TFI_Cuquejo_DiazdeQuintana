package ar.edu.utn.tupad.sigcoin.repositories;

import ar.edu.utn.tupad.sigcoin.domain.entities.ValorIndiceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Optional;

public interface ValorIndiceRepository extends JpaRepository<ValorIndiceEntity, Long> {

    // Valor exacto de un índice en una fecha
    Optional<ValorIndiceEntity> findByTipoIndiceEntityIdAndFecha(Long tipoIndiceId, LocalDate fecha);

    // Último valor cargado hasta una fecha (sirve para estimar cuando el índice todavía no salió)
    Optional<ValorIndiceEntity> findFirstByTipoIndiceEntityIdAndFechaLessThanEqualOrderByFechaDesc(Long tipoIndiceId, LocalDate fecha);
}