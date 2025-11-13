package davivienda.co.To_Do.infrastructure.adapters.persistence.mappers;

import davivienda.co.To_Do.domain.model.Usuario;
import davivienda.co.To_Do.infrastructure.adapters.persistence.entities.UsuarioEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class UsuarioMapperTest {

    private UsuarioMapper mapper;

    @BeforeEach
    void setUp() {
        mapper = new UsuarioMapper();
    }

    @Test
    void toDomain_debeConvertirEntityADomain() {
        UsuarioEntity entity = UsuarioEntity.builder()
                .id(UUID.randomUUID())
                .email("test@example.com")
                .nombre("Test User")
                .fechaCreacion(LocalDateTime.now())
                .build();

        Usuario result = mapper.toDomain(entity);

        assertNotNull(result);
        assertEquals(entity.getId(), result.getId());
        assertEquals(entity.getEmail(), result.getEmail());
        assertEquals(entity.getNombre(), result.getNombre());
        assertEquals(entity.getFechaCreacion(), result.getFechaCreacion());
    }

    @Test
    void toEntity_debeConvertirDomainAEntity() {
        Usuario usuario = Usuario.builder()
                .id(UUID.randomUUID())
                .email("test@example.com")
                .nombre("Test User")
                .fechaCreacion(LocalDateTime.now())
                .build();

        UsuarioEntity result = mapper.toEntity(usuario);

        assertNotNull(result);
        assertEquals(usuario.getId(), result.getId());
        assertEquals(usuario.getEmail(), result.getEmail());
        assertEquals(usuario.getNombre(), result.getNombre());
        assertEquals(usuario.getFechaCreacion(), result.getFechaCreacion());
    }

    @Test
    void toDomain_conNull_debeRetornarNull() {
        Usuario result = mapper.toDomain(null);
        assertNull(result);
    }

    @Test
    void toEntity_conNull_debeRetornarNull() {
        UsuarioEntity result = mapper.toEntity(null);
        assertNull(result);
    }
}
