package davivienda.co.To_Do.application.service;

import davivienda.co.To_Do.domain.model.EstadoTarea;
import davivienda.co.To_Do.domain.model.PrioridadTarea;
import davivienda.co.To_Do.domain.model.Tarea;
import davivienda.co.To_Do.domain.port.incoming.TareaUseCase;
import davivienda.co.To_Do.domain.port.outgoing.TareaRepositoryPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class TareaService implements TareaUseCase {

    private final TareaRepositoryPort tareaRepositoryPort;

    @Override
    @Transactional(readOnly = true)
    public List<Tarea> obtenerTareasPorUsuario(UUID usuarioId) {
        log.debug("Obteniendo tareas para usuario ID: {}", usuarioId);
        return tareaRepositoryPort.buscarPorUsuarioId(usuarioId);
    }

    @Override
    @Transactional(readOnly = true)
    public Tarea obtenerTareaPorId(UUID id, UUID usuarioId) {
        log.debug("Obteniendo tarea {} para usuario ID: {}", id, usuarioId);
        Tarea tarea = tareaRepositoryPort.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada con ID: " + id));

        if (!tarea.getUsuario().getId().equals(usuarioId)) {
            throw new RuntimeException("No tienes permiso para ver esta tarea");
        }

        return tarea;
    }

    @Override
    @Transactional
    public Tarea crearTarea(Tarea tarea) {
        log.debug("Creando tarea para usuario ID: {}", tarea.getUsuario().getId());

        if (tarea.getEstado() == null) {
            tarea.setEstado(EstadoTarea.PENDIENTE);
        }

        tarea.setId(UUID.randomUUID());
        tarea.setFechaCreacion(LocalDateTime.now());
        tarea.setFechaActualizacion(LocalDateTime.now());

        Tarea tareaGuardada = tareaRepositoryPort.guardar(tarea);
        log.info("Tarea creada con ID: {}", tareaGuardada.getId());

        return tareaGuardada;
    }

    @Override
    @Transactional
    public Tarea actualizarTarea(Tarea tarea) {
        log.debug("Actualizando tarea {} para usuario ID: {}", tarea.getId(), tarea.getUsuario().getId());

        Tarea tareaExistente = tareaRepositoryPort.buscarPorId(tarea.getId())
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada con ID: " + tarea.getId()));

        if (!tareaExistente.getUsuario().getId().equals(tarea.getUsuario().getId())) {
            throw new RuntimeException("No tienes permiso para actualizar esta tarea");
        }

        tarea.setFechaCreacion(tareaExistente.getFechaCreacion());
        tarea.setFechaActualizacion(LocalDateTime.now());

        Tarea tareaActualizada = tareaRepositoryPort.guardar(tarea);
        log.info("Tarea {} actualizada", tareaActualizada.getId());

        return tareaActualizada;
    }

    @Override
    @Transactional
    public void eliminarTarea(UUID id, UUID usuarioId) {
        log.debug("Eliminando tarea {} para usuario ID: {}", id, usuarioId);

        Tarea tarea = tareaRepositoryPort.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada con ID: " + id));

        if (!tarea.getUsuario().getId().equals(usuarioId)) {
            throw new RuntimeException("No tienes permiso para eliminar esta tarea");
        }

        tareaRepositoryPort.eliminar(id);
        log.info("Tarea {} eliminada", id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Tarea> filtrarPorEstado(UUID usuarioId, EstadoTarea estado) {
        log.debug("Filtrando tareas por estado {} para usuario ID: {}", estado, usuarioId);
        return tareaRepositoryPort.buscarPorUsuarioIdYEstado(usuarioId, estado);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Tarea> filtrarPorPrioridad(UUID usuarioId, PrioridadTarea prioridad) {
        log.debug("Filtrando tareas por prioridad {} para usuario ID: {}", prioridad, usuarioId);
        return tareaRepositoryPort.buscarPorUsuarioIdYPrioridad(usuarioId, prioridad);
    }
}
