package ar.edu.utn.tupad.sigcoin.repositories;

import ar.edu.utn.tupad.sigcoin.domain.entities.TipoIndiceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TipoIndiceRepository extends JpaRepository<TipoIndiceEntity, Long> {

    // Para los combos del frontend: solo los índices en uso
    List<TipoIndiceEntity> findByActivoTrue();
}
