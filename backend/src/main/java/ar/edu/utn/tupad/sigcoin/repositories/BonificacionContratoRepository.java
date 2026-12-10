package ar.edu.utn.tupad.sigcoin.repositories;

import ar.edu.utn.tupad.sigcoin.domain.entities.BonificacionContratoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface BonificacionContratoRepository extends JpaRepository<BonificacionContratoEntity, Long> {

    // Bonificaciones que aplican a un período: empezaron antes o ese mes, y no terminaron (o son definitivas)
    @Query("""
            SELECT b FROM BonificacionContratoEntity b
            WHERE b.contratoEntity.id = :contratoId
              AND b.desde <= :periodo
              AND (b.hasta IS NULL OR b.hasta >= :periodo)
            """)
    List<BonificacionContratoEntity> findVigentesEnPeriodo(@Param("contratoId") Long contratoId,
                                                           @Param("periodo") LocalDate periodo);
}
