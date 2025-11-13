package davivienda.co.To_Do.infrastructure.adapters.persistence;

import davivienda.co.To_Do.domain.model.Usuario;
import davivienda.co.To_Do.infrastructure.adapters.persistence.entities.UsuarioEntity;
import davivienda.co.To_Do.infrastructure.adapters.persistence.mappers.UsuarioMapper;
import davivienda.co.To_Do.infrastructure.adapters.persistence.repositories.UsuarioJpaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UsuarioRepositoryAdapterTest {

    @Mock
    private UsuarioJpaRepository usuarioJpaRepository;

    @Mock
    private UsuarioMapper usuarioMapper;

    @InjectMocks
    private UsuarioRepositoryAdapter adapter;

    private Usuario usuarioDomain;
    private UsuarioEntity usuarioEntity;

    @BeforeEach
    void setUp() {
        usuarioDomain = Usuario.builder()
                .id(UUID.randomUUID())
                .email("test@example.com")
                .nombre("Test User")
                .fechaCreacion(LocalDateTime.now())
                .build();

        usuarioEntity = UsuarioEntity.builder()
                .id(usuarioDomain.getId())
                .email(usuarioDomain.getEmail())
                .nombre(usuarioDomain.getNombre())
                .fechaCreacion(usuarioDomain.getFechaCreacion())
                .build();
    }

    @Test
    void guardar_debeGuardarYRetornarUsuario() {
        when(usuarioMapper.toEntity(usuarioDomain)).thenReturn(usuarioEntity);
        when(usuarioJpaRepository.save(usuarioEntity)).thenReturn(usuarioEntity);
        when(usuarioMapper.toDomain(usuarioEntity)).thenReturn(usuarioDomain);

        Usuario result = adapter.guardar(usuarioDomain);

        assertNotNull(result);
        assertEquals(usuarioDomain.getEmail(), result.getEmail());
        verify(usuarioJpaRepository, times(1)).save(any());
    }

    @Test
    void buscarPorId_debeRetornarUsuarioEncontrado() {
        when(usuarioJpaRepository.findById(usuarioDomain.getId()))
                .thenReturn(Optional.of(usuarioEntity));
        when(usuarioMapper.toDomain(usuarioEntity)).thenReturn(usuarioDomain);

        Optional<Usuario> result = adapter.buscarPorId(usuarioDomain.getId());

        assertTrue(result.isPresent());
        assertEquals(usuarioDomain.getEmail(), result.get().getEmail());
    }

    @Test
    void buscarPorEmail_debeRetornarUsuario() {
        when(usuarioJpaRepository.findByEmail("test@example.com"))
                .thenReturn(Optional.of(usuarioEntity));
        when(usuarioMapper.toDomain(usuarioEntity)).thenReturn(usuarioDomain);

        Optional<Usuario> result = adapter.buscarPorEmail("test@example.com");

        assertTrue(result.isPresent());
        assertEquals("test@example.com", result.get().getEmail());
    }

    @Test
    void eliminar_debeEliminarUsuario() {
        UUID id = UUID.randomUUID();
        doNothing().when(usuarioJpaRepository).deleteById(id);

        adapter.eliminar(id);

        verify(usuarioJpaRepository, times(1)).deleteById(id);
    }
}
