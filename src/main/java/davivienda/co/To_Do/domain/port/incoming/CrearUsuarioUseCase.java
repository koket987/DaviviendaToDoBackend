package davivienda.co.To_Do.domain.port.incoming;


import davivienda.co.To_Do.domain.model.Usuario;

import java.util.Optional;
import java.util.UUID;

public interface CrearUsuarioUseCase {
    Usuario crearUsuario(String email, String nombre, String entraIdUserId);
    Optional<Usuario> buscarPorEmail(String email);
    Optional<Usuario> buscarPorEntraId(String entraIdUserId);
    Usuario actualizarUsuario(UUID id, String nombre);
}
