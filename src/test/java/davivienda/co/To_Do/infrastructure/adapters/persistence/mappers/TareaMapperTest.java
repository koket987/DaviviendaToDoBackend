package davivienda.co.To_Do.infrastructure.adapters.persistence.mappers;

import davivienda.co.To_Do.domain.model.EstadoTarea;
import davivienda.co.To_Do.domain.model.PrioridadTarea;
import davivienda.co.To_Do.domain.model.Tarea;
import davivienda.co.To_Do.domain.model.Usuario;
import davivienda.co.To_Do.infrastructure.adapters.persistence.entities.TareaEntity;
import davivienda.co.To_Do.infrastructure.adapters.persistence.entities.UsuarioEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TareaMapperTest {

    @Mock
    private UsuarioMapper usuarioMapper;

    @InjectMocks
    private TareaMapper tareaMapper;

    private Usuario usuario;
    private UsuarioEntity usuarioEntity;

    @BeforeEach
    void setUp() {
        usuario = Usuario.builder()
                .id(UUID.randomUUID())
                .email("test@example.com")
                .nombre("Test")
                .build();

        usuarioEntity = UsuarioEntity.builder()
                .id(usuario.getId())
                .email(usuario.getEmail())
                .nombre(usuario.getNombre())
                .build();
    }

    @Test
    void toDomain_debeConvertirEntityADomain() {
        // Arrange
        TareaEntity entity = TareaEntity.builder()
                .id(UUID.randomUUID())
                .titulo("Test")
                .descripcion("Desc")
                .prioridad("ALTA")
                .estado("PENDIENTE")
                .usuario(usuarioEntity)
                .fechaCreacion(LocalDateTime.now())
                .fechaActualizacion(LocalDateTime.now())
                .build();

        when(usuarioMapper.toDomain(usuarioEntity)).thenReturn(usuario);

        // Act
        Tarea result = tareaMapper.toDomain(entity);

        // Assert
        assertNotNull(result);
        assertEquals(entity.getId(), result.getId());
        assertEquals(entity.getTitulo(), result.getTitulo());
        assertEquals(PrioridadTarea.ALTA, result.getPrioridad());
        assertEquals(EstadoTarea.PENDIENTE, result.getEstado());
    }

    @Test
    void toEntity_debeConvertirDomainAEntity() {
        // Arrange
        Tarea tarea = Tarea.builder()
                .id(UUID.randomUUID())
                .titulo("Test")
                .descripcion("Desc")
                .prioridad(PrioridadTarea.MEDIA)
                .estado(EstadoTarea.EN_PROGRESO)
                .usuario(usuario)
                .fechaCreacion(LocalDateTime.now())
                .fechaActualizacion(LocalDateTime.now())
                .build();

        when(usuarioMapper.toEntity(usuario)).thenReturn(usuarioEntity);

        // Act
        TareaEntity result = tareaMapper.toEntity(tarea);

        // Assert
        assertNotNull(result);
        assertEquals(tarea.getId(), result.getId());
        assertEquals(tarea.getTitulo(), result.getTitulo());
        assertEquals("MEDIA", result.getPrioridad());
        assertEquals("EN_PROGRESO", result.getEstado());
    }

    @Test
    void toDomain_conNull_debeRetornarNull() {
        // Act
        Tarea result = tareaMapper.toDomain(null);

        // Assert
        assertNull(result);
    }

    @Test
    void toEntity_conNull_debeRetornarNull() {
        // Act
        TareaEntity result = tareaMapper.toEntity(null);

        // Assert
        assertNull(result);
    }
}
