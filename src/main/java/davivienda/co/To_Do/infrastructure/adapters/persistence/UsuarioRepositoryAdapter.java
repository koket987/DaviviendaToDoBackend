package davivienda.co.To_Do.infrastructure.adapters.persistence;

import davivienda.co.To_Do.domain.model.Usuario;
import davivienda.co.To_Do.domain.port.outgoing.UsuarioRepositoryPort;
import davivienda.co.To_Do.infrastructure.adapters.persistence.entities.UsuarioEntity;
import davivienda.co.To_Do.infrastructure.adapters.persistence.mappers.UsuarioMapper;
import davivienda.co.To_Do.infrastructure.adapters.persistence.repositories.UsuarioJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class UsuarioRepositoryAdapter implements UsuarioRepositoryPort {

    private final UsuarioJpaRepository usuarioJpaRepository;
    private final UsuarioMapper usuarioMapper;

    @Override
    public Usuario guardar(Usuario usuario) {
        UsuarioEntity entity = usuarioMapper.toEntity(usuario);
        UsuarioEntity savedEntity = usuarioJpaRepository.save(entity);
        return usuarioMapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Usuario> buscarPorId(UUID id) {
        return usuarioJpaRepository.findById(id)
                .map(usuarioMapper::toDomain);
    }

    @Override
    public Optional<Usuario> buscarPorEmail(String email) {
        return usuarioJpaRepository.findByEmail(email)
                .map(usuarioMapper::toDomain);
    }

    @Override
    public void eliminar(UUID id) {
        usuarioJpaRepository.deleteById(id);
    }
}
