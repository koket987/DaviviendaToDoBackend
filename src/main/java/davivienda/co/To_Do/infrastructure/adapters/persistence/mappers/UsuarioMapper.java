package davivienda.co.To_Do.infrastructure.adapters.persistence.mappers;

import davivienda.co.To_Do.domain.model.Usuario;
import davivienda.co.To_Do.infrastructure.adapters.persistence.entities.UsuarioEntity;
import org.springframework.stereotype.Component;

@Component
public class UsuarioMapper {

    public Usuario toDomain(UsuarioEntity entity) {
        if (entity == null) return null;

        return Usuario.builder()
                .id(entity.getId())
                .email(entity.getEmail())
                .nombre(entity.getNombre())
                .fechaCreacion(entity.getFechaCreacion())
                .build();
    }

    public UsuarioEntity toEntity(Usuario usuario) {
        if (usuario == null) return null;

        return UsuarioEntity.builder()
                .id(usuario.getId())
                .email(usuario.getEmail())
                .nombre(usuario.getNombre())
                .fechaCreacion(usuario.getFechaCreacion())
                .build();
    }
}
