package davivienda.co.To_Do.infrastructure.adapters.persistence;

import davivienda.co.To_Do.domain.model.EstadoTarea;
import davivienda.co.To_Do.domain.model.PrioridadTarea;
import davivienda.co.To_Do.domain.model.Tarea;
import davivienda.co.To_Do.domain.model.Usuario;
import davivienda.co.To_Do.infrastructure.adapters.persistence.entities.TareaEntity;
import davivienda.co.To_Do.infrastructure.adapters.persistence.entities.UsuarioEntity;
import davivienda.co.To_Do.infrastructure.adapters.persistence.mappers.TareaMapper;
import davivienda.co.To_Do.infrastructure.adapters.persistence.repositories.TareaJpaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TareaRepositoryAdapterTest {

    @Mock
    private TareaJpaRepository tareaJpaRepository;

    @Mock
    private TareaMapper tareaMapper;

    @InjectMocks
    private TareaRepositoryAdapter adapter;

    private Tarea tareaDomain;
    private TareaEntity tareaEntity;

    @BeforeEach
    void setUp() {
        Usuario usuario = Usuario.builder()
                .id(UUID.randomUUID())
                .email("test@example.com")
                .nombre("Test")
                .build();

        tareaDomain = Tarea.builder()
                .id(UUID.randomUUID())
                .titulo("Test")
                .descripcion("Desc")
                .prioridad(PrioridadTarea.ALTA)
                .estado(EstadoTarea.PENDIENTE)
                .usuario(usuario)
                .fechaCreacion(LocalDateTime.now())
                .fechaActualizacion(LocalDateTime.now())
                .build();

        UsuarioEntity usuarioEntity = UsuarioEntity.builder()
                .id(usuario.getId())
                .email(usuario.getEmail())
                .nombre(usuario.getNombre())
                .build();

        tareaEntity = TareaEntity.builder()
                .id(tareaDomain.getId())
                .titulo(tareaDomain.getTitulo())
                .descripcion(tareaDomain.getDescripcion())
                .prioridad("ALTA")
                .estado("PENDIENTE")
                .usuario(usuarioEntity)
                .fechaCreacion(tareaDomain.getFechaCreacion())
                .fechaActualizacion(tareaDomain.getFechaActualizacion())
                .build();
    }

    @Test
    void guardar_debeGuardarYRetornarTarea() {
        // Arrange
        when(tareaMapper.toEntity(tareaDomain)).thenReturn(tareaEntity);
        when(tareaJpaRepository.save(tareaEntity)).thenReturn(tareaEntity);
        when(tareaMapper.toDomain(tareaEntity)).thenReturn(tareaDomain);

        // Act
        Tarea result = adapter.guardar(tareaDomain);

        // Assert
        assertNotNull(result);
        assertEquals(tareaDomain.getTitulo(), result.getTitulo());
        verify(tareaJpaRepository, times(1)).save(any(TareaEntity.class));
    }

    @Test
    void buscarPorId_debeRetornarTareaEncontrada() {
        // Arrange
        when(tareaJpaRepository.findById(tareaDomain.getId()))
                .thenReturn(Optional.of(tareaEntity));
        when(tareaMapper.toDomain(tareaEntity)).thenReturn(tareaDomain);

        // Act
        Optional<Tarea> result = adapter.buscarPorId(tareaDomain.getId());

        // Assert
        assertTrue(result.isPresent());
        assertEquals(tareaDomain.getTitulo(), result.get().getTitulo());
    }

    @Test
    void buscarPorUsuarioId_debeRetornarListaDeTareas() {
        // Arrange
        UUID usuarioId = tareaDomain.getUsuario().getId();
        when(tareaJpaRepository.findByUsuarioId(usuarioId))
                .thenReturn(Arrays.asList(tareaEntity));
        when(tareaMapper.toDomain(tareaEntity)).thenReturn(tareaDomain);

        // Act
        List<Tarea> result = adapter.buscarPorUsuarioId(usuarioId);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
    }

    @Test
    void eliminar_debeEliminarTarea() {
        // Arrange
        UUID id = UUID.randomUUID();
        doNothing().when(tareaJpaRepository).deleteById(id);

        // Act
        adapter.eliminar(id);

        // Assert
        verify(tareaJpaRepository, times(1)).deleteById(id);
    }
}
