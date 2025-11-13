package davivienda.co.To_Do.domain.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class TareaTest {

    @Test
    void crearTarea_conBuilder_debeTenerTodosLosCampos() {
        UUID id = UUID.randomUUID();
        Usuario usuario = Usuario.builder()
                .id(UUID.randomUUID())
                .email("test@example.com")
                .nombre("Test User")
                .build();

        LocalDateTime ahora = LocalDateTime.now();

        Tarea tarea = Tarea.builder()
                .id(id)
                .titulo("Tarea de prueba")
                .descripcion("Descripción")
                .prioridad(PrioridadTarea.ALTA)
                .estado(EstadoTarea.PENDIENTE)
                .usuario(usuario)
                .fechaCreacion(ahora)
                .fechaActualizacion(ahora)
                .build();

        assertNotNull(tarea);
        assertEquals(id, tarea.getId());
        assertEquals("Tarea de prueba", tarea.getTitulo());
        assertEquals("Descripción", tarea.getDescripcion());
        assertEquals(PrioridadTarea.ALTA, tarea.getPrioridad());
        assertEquals(EstadoTarea.PENDIENTE, tarea.getEstado());
        assertEquals(usuario, tarea.getUsuario());
        assertEquals(ahora, tarea.getFechaCreacion());
        assertEquals(ahora, tarea.getFechaActualizacion());
    }

    @Test
    void tareaBuilder_debePermitirModificaciones() {
        Tarea tarea = Tarea.builder()
                .titulo("Original")
                .descripcion("Desc original")
                .prioridad(PrioridadTarea.BAJA)
                .estado(EstadoTarea.PENDIENTE)
                .build();

        // Modificar con setters
        tarea.setTitulo("Modificado");
        tarea.setDescripcion("Nueva descripción");
        tarea.setPrioridad(PrioridadTarea.URGENTE);
        tarea.setEstado(EstadoTarea.COMPLETADA);

        assertEquals("Modificado", tarea.getTitulo());
        assertEquals("Nueva descripción", tarea.getDescripcion());
        assertEquals(PrioridadTarea.URGENTE, tarea.getPrioridad());
        assertEquals(EstadoTarea.COMPLETADA, tarea.getEstado());
    }

    @Test
    void tarea_conMismosValores_debeSerIgual() {
        UUID id = UUID.randomUUID();

        Tarea tarea1 = Tarea.builder().id(id).titulo("Test").build();
        Tarea tarea2 = Tarea.builder().id(id).titulo("Test").build();

        assertEquals(tarea1, tarea2);
        assertEquals(tarea1.hashCode(), tarea2.hashCode());
    }

    @Test
    void tareaNoArgs_debeCrearseVacia() {
        Tarea tarea = new Tarea();
        assertNotNull(tarea);
        assertNull(tarea.getId());
        assertNull(tarea.getTitulo());
    }

    @Test
    void tareaAllArgs_debeCrearseConTodosLosArgs() {
        UUID id = UUID.randomUUID();
        Usuario usuario = Usuario.builder().id(UUID.randomUUID()).email("test@test.com").build();
        LocalDateTime ahora = LocalDateTime.now();

        Tarea tarea = new Tarea(
                id,
                "Titulo",
                "Descripcion",
                PrioridadTarea.MEDIA,
                EstadoTarea.EN_PROGRESO,
                usuario,
                ahora,
                ahora
        );

        assertNotNull(tarea);
        assertEquals(id, tarea.getId());
        assertEquals("Titulo", tarea.getTitulo());
    }

    @Test
    void testToString_debeContenerCamposImportantes() {
        Tarea tarea = Tarea.builder()
                .id(UUID.randomUUID())
                .titulo("Test")
                .build();

        String toString = tarea.toString();

        assertNotNull(toString);
        assertTrue(toString.contains("Test"));
    }
}
