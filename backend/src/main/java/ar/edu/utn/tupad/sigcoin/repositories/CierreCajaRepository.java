package ar.edu.utn.tupad.sigcoin.repositories;

import ar.edu.utn.tupad.sigcoin.domain.entities.CierreCajaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CierreCajaRepository extends JpaRepository<CierreCajaEntity, Long> {

    // Último cierre de una caja (para calcular el saldo desde ahí)
    Optional<CierreCajaEntity> findFirstByCajaEntityIdOrderByFechaDesc(Long cajaId);
}
