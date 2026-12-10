package ar.edu.utn.tupad.sigcoin.repositories;

import ar.edu.utn.tupad.sigcoin.domain.entities.PagoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

public interface PagoRepository extends JpaRepository<PagoEntity, Long> {

    // Pagos de una liquidación, en el orden en que se hicieron
    List<PagoEntity> findByLiquidacionEntityIdOrderByFechaAsc(Long liquidacionId);

    // Total pagado de una liquidación (para calcular el saldo pendiente)
    @Query("SELECT COALESCE(SUM(p.importe), 0) FROM PagoEntity p WHERE p.liquidacionEntity.id = :liquidacionId")
    BigDecimal sumarPagos(@Param("liquidacionId") Long liquidacionId);
}
