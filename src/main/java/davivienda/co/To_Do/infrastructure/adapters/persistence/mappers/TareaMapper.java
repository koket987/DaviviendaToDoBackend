package davivienda.co.To_Do.infrastructure.adapters.persistence.mappers;

import davivienda.co.To_Do.domain.model.EstadoTarea;
import davivienda.co.To_Do.domain.model.PrioridadTarea;
import davivienda.co.To_Do.domain.model.Tarea;
import davivienda.co.To_Do.infrastructure.adapters.persistence.entities.TareaEntity;
import org.springframework.stereotype.Component;

@Component
public class TareaMapper {

    private final UsuarioMapper usuarioMapper;

    public TareaMapper(UsuarioMapper usuarioMapper) {
        this.usuarioMapper = usuarioMapper;
    }

    public Tarea toDomain(TareaEntity entity) {
        if (entity == null) return null;

        return Tarea.builder()
                .id(entity.getId())
                .titulo(entity.getTitulo())
                .descripcion(entity.getDescripcion())
                .prioridad(PrioridadTarea.valueOf(entity.getPrioridad()))
                .estado(EstadoTarea.valueOf(entity.getEstado()))
                .usuario(usuarioMapper.toDomain(entity.getUsuario()))
                .fechaCreacion(entity.getFechaCreacion())
                .fechaActualizacion(entity.getFechaActualizacion())
                .build();
    }

    public TareaEntity toEntity(Tarea tarea) {
        if (tarea == null) return null;

        return TareaEntity.builder()
                .id(tarea.getId())
                .titulo(tarea.getTitulo())
                .descripcion(tarea.getDescripcion())
                .prioridad(tarea.getPrioridad().name())
                .estado(tarea.getEstado().name())
                .usuario(usuarioMapper.toEntity(tarea.getUsuario()))
                .fechaCreacion(tarea.getFechaCreacion())
                .fechaActualizacion(tarea.getFechaActualizacion())
                .build();
    }
}
