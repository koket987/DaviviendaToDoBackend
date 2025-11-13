package davivienda.co.To_Do.infrastructure.adapters.persistence;

import davivienda.co.To_Do.domain.model.EstadoTarea;
import davivienda.co.To_Do.domain.model.PrioridadTarea;
import davivienda.co.To_Do.domain.model.Tarea;
import davivienda.co.To_Do.domain.port.outgoing.TareaRepositoryPort;
import davivienda.co.To_Do.infrastructure.adapters.persistence.entities.TareaEntity;
import davivienda.co.To_Do.infrastructure.adapters.persistence.mappers.TareaMapper;
import davivienda.co.To_Do.infrastructure.adapters.persistence.repositories.TareaJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class TareaRepositoryAdapter implements TareaRepositoryPort {

    private final TareaJpaRepository tareaJpaRepository;
    private final TareaMapper tareaMapper;

    @Override
    public Tarea guardar(Tarea tarea) {
        TareaEntity entity = tareaMapper.toEntity(tarea);
        TareaEntity savedEntity = tareaJpaRepository.save(entity);
        return tareaMapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Tarea> buscarPorId(UUID id) {
        return tareaJpaRepository.findById(id)
                .map(tareaMapper::toDomain);
    }

    @Override
    public List<Tarea> buscarPorUsuarioId(UUID usuarioId) {
        return tareaJpaRepository.findByUsuarioId(usuarioId)
                .stream()
                .map(tareaMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Tarea> buscarPorUsuarioIdYEstado(UUID usuarioId, EstadoTarea estado) {
        return tareaJpaRepository.findByUsuarioIdAndEstado(usuarioId, estado.name())
                .stream()
                .map(tareaMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Tarea> buscarPorUsuarioIdYPrioridad(UUID usuarioId, PrioridadTarea prioridad) {
        return tareaJpaRepository.findByUsuarioIdAndPrioridad(usuarioId, prioridad.name())
                .stream()
                .map(tareaMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void eliminar(UUID id) {
        tareaJpaRepository.deleteById(id);
    }
}
