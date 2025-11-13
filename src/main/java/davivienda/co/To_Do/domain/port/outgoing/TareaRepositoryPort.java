package davivienda.co.To_Do.domain.port.outgoing;


import davivienda.co.To_Do.domain.model.EstadoTarea;
import davivienda.co.To_Do.domain.model.PrioridadTarea;
import davivienda.co.To_Do.domain.model.Tarea;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TareaRepositoryPort {
    Tarea guardar(Tarea tarea);
    Optional<Tarea> buscarPorId(UUID id);
    List<Tarea> buscarPorUsuarioId(UUID usuarioId);
    List<Tarea> buscarPorUsuarioIdYEstado(UUID usuarioId, EstadoTarea estado);
    List<Tarea> buscarPorUsuarioIdYPrioridad(UUID usuarioId, PrioridadTarea prioridad);
    void eliminar(UUID id);
}
