package ar.edu.utn.tupad.sigcoin.repositories;

import ar.edu.utn.tupad.sigcoin.domain.entities.AjusteContratoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AjusteContratoRepository extends JpaRepository<AjusteContratoEntity, Long> {

    // Historial de ajustes de un contrato, del más reciente al más viejo
    List<AjusteContratoEntity> findByContratoEntityIdOrderByFechaAplicacionDesc(Long contratoId);

    // Último ajuste de un contrato (para saber desde qué valor del índice calcular el próximo)
    Optional<AjusteContratoEntity> findFirstByContratoEntityIdOrderByFechaAplicacionDesc(Long contratoId);

    // Ajustes provisorios pendientes de confirmar cuando salga el índice real
    List<AjusteContratoEntity> findByProvisorioTrue();
}
