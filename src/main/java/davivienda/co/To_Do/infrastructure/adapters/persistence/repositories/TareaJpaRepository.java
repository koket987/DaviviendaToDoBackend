package davivienda.co.To_Do.infrastructure.adapters.persistence.repositories;

import davivienda.co.To_Do.infrastructure.adapters.persistence.entities.TareaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface TareaJpaRepository extends JpaRepository<TareaEntity, UUID> {

    List<TareaEntity> findByUsuarioId(UUID usuarioId);

    List<TareaEntity> findByUsuarioIdAndEstado(UUID usuarioId, String estado);

    List<TareaEntity> findByUsuarioIdAndPrioridad(UUID usuarioId, String prioridad);
}
