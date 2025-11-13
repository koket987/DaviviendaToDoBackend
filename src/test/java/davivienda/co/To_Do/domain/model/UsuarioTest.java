package davivienda.co.To_Do.domain.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class UsuarioTest {

    @Test
    void crearUsuario_conBuilder_debeTenerEmailYNombre() {
        UUID id = UUID.randomUUID();
        LocalDateTime ahora = LocalDateTime.now();

        Usuario usuario = Usuario.builder()
                .id(id)
                .email("test@davivienda.com")
                .nombre("Test User")
                .fechaCreacion(ahora)
                .build();

        assertNotNull(usuario);
        assertEquals(id, usuario.getId());
        assertEquals("test@davivienda.com", usuario.getEmail());
        assertEquals("Test User", usuario.getNombre());
        assertEquals(ahora, usuario.getFechaCreacion());
    }

    @Test
    void usuario_debePermitirModificarEmail() {
        Usuario usuario = Usuario.builder()
                .email("original@test.com")
                .nombre("Original")
                .build();

        usuario.setEmail("nuevo@test.com");
        usuario.setNombre("Nuevo Nombre");

        assertEquals("nuevo@test.com", usuario.getEmail());
        assertEquals("Nuevo Nombre", usuario.getNombre());
    }

    @Test
    void usuarioNoArgs_debeCrearseVacio() {
        Usuario usuario = new Usuario();
        assertNotNull(usuario);
        assertNull(usuario.getId());
        assertNull(usuario.getEmail());
    }


    @Test
    void usuario_conMismosValores_debeSerIgual() {
        UUID id = UUID.randomUUID();

        Usuario usuario1 = Usuario.builder().id(id).email("test@test.com").build();
        Usuario usuario2 = Usuario.builder().id(id).email("test@test.com").build();

        assertEquals(usuario1, usuario2);
        assertEquals(usuario1.hashCode(), usuario2.hashCode());
    }

    @Test
    void testToString_debeContenerEmail() {
        Usuario usuario = Usuario.builder()
                .email("test@example.com")
                .nombre("Test")
                .build();

        String toString = usuario.toString();

        assertNotNull(toString);
        assertTrue(toString.contains("test@example.com"));
    }
}
