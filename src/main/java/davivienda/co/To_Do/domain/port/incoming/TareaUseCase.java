package davivienda.co.To_Do.domain.port.incoming;

import davivienda.co.To_Do.domain.model.EstadoTarea;
import davivienda.co.To_Do.domain.model.PrioridadTarea;
import davivienda.co.To_Do.domain.model.Tarea;

import java.util.List;
import java.util.UUID;

public interface TareaUseCase {

    List<Tarea> obtenerTareasPorUsuario(UUID usuarioId);

    Tarea obtenerTareaPorId(UUID id, UUID usuarioId);

    Tarea crearTarea(Tarea tarea);

    Tarea actualizarTarea(Tarea tarea);

    void eliminarTarea(UUID id, UUID usuarioId);

    List<Tarea> filtrarPorEstado(UUID usuarioId, EstadoTarea estado);

    List<Tarea> filtrarPorPrioridad(UUID usuarioId, PrioridadTarea prioridad);
}
