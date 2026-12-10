package ar.edu.utn.tupad.sigcoin.repositories;

import ar.edu.utn.tupad.sigcoin.domain.entities.LiquidacionEntity;
import ar.edu.utn.tupad.sigcoin.domain.enums.EstadoLiquidacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface LiquidacionRepository extends JpaRepository<LiquidacionEntity, Long> {

    // Para no liquidar dos veces el mismo período de un contrato
    boolean existsByContratoEntityIdAndPeriodo(Long contratoId, LocalDate periodo);

    Optional<LiquidacionEntity> findByContratoEntityIdAndPeriodo(Long contratoId, LocalDate periodo);

    // Historial de un contrato, del período más reciente al más viejo
    List<LiquidacionEntity> findByContratoEntityIdOrderByPeriodoDesc(Long contratoId);

    // Ej: deudas abiertas (PENDIENTE y PAGADA_PARCIAL)
    List<LiquidacionEntity> findByEstadoIn(Collection<EstadoLiquidacion> estados);
}
