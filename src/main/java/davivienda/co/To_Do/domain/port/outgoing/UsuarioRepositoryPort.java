package davivienda.co.To_Do.domain.port.outgoing;

import davivienda.co.To_Do.domain.model.Usuario;

import java.util.Optional;
import java.util.UUID;

public interface UsuarioRepositoryPort {
    Usuario guardar(Usuario usuario);
    Optional<Usuario> buscarPorId(UUID id);
    Optional<Usuario> buscarPorEmail(String email);
    void eliminar(UUID id);
}
