package ar.edu.utn.tupad.sigcoin.repositories;

import ar.edu.utn.tupad.sigcoin.domain.entities.MovimientoCajaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public interface MovimientoCajaRepository extends JpaRepository<MovimientoCajaEntity, Long> {

    // Ingresos menos egresos de toda la historia de la caja (cuando todavía no hubo cierres)
    @Query("""
            SELECT COALESCE(SUM(CASE WHEN m.tipo = ar.edu.utn.tupad.sigcoin.domain.enums.TipoMovimiento.INGRESO
                                     THEN m.importe ELSE -m.importe END), 0)
            FROM MovimientoCajaEntity m
            WHERE m.cajaEntity.id = :cajaId
            """)
    BigDecimal sumarMovimientos(@Param("cajaId") Long cajaId);

    // Ingresos menos egresos posteriores a una fecha (desde el último cierre)
    @Query("""
            SELECT COALESCE(SUM(CASE WHEN m.tipo = ar.edu.utn.tupad.sigcoin.domain.enums.TipoMovimiento.INGRESO
                                     THEN m.importe ELSE -m.importe END), 0)
            FROM MovimientoCajaEntity m
            WHERE m.cajaEntity.id = :cajaId AND m.fechaHora > :desde
            """)
    BigDecimal sumarMovimientosDesde(@Param("cajaId") Long cajaId, @Param("desde") LocalDateTime desde);
}
