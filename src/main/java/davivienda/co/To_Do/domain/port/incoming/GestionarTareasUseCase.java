package davivienda.co.To_Do.domain.port.incoming;


import davivienda.co.To_Do.domain.model.EstadoTarea;
import davivienda.co.To_Do.domain.model.PrioridadTarea;
import davivienda.co.To_Do.domain.model.Tarea;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface GestionarTareasUseCase {
    Tarea crearTarea(String titulo, String descripcion, PrioridadTarea prioridad, UUID usuarioId);
    Optional<Tarea> obtenerTareaPorId(UUID id);
    List<Tarea> listarTareasPorUsuario(UUID usuarioId);
    List<Tarea> filtrarTareasPorEstado(UUID usuarioId, EstadoTarea estado);
    List<Tarea> filtrarTareasPorPrioridad(UUID usuarioId, PrioridadTarea prioridad);
    Tarea actualizarTarea(UUID id, String titulo, String descripcion, PrioridadTarea prioridad);
    Tarea cambiarEstadoTarea(UUID id, EstadoTarea nuevoEstado);
    void eliminarTarea(UUID id);
}
