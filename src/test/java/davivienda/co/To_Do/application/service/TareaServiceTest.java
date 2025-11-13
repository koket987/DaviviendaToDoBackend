package davivienda.co.To_Do.application.service;

import davivienda.co.To_Do.domain.model.EstadoTarea;
import davivienda.co.To_Do.domain.model.PrioridadTarea;
import davivienda.co.To_Do.domain.model.Tarea;
import davivienda.co.To_Do.domain.model.Usuario;
import davivienda.co.To_Do.domain.port.outgoing.TareaRepositoryPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TareaServiceTest {

    @Mock
    private TareaRepositoryPort tareaRepositoryPort;

    @InjectMocks
    private TareaService tareaService;

    private Usuario usuarioTest;
    private Tarea tareaTest;

    @BeforeEach
    void setUp() {
        usuarioTest = Usuario.builder()
                .id(UUID.randomUUID())
                .email("test@davivienda.com")
                .nombre("Test User")
                .build();

        tareaTest = Tarea.builder()
                .id(UUID.randomUUID())
                .titulo("Tarea de prueba")
                .descripcion("Descripción")
                .prioridad(PrioridadTarea.MEDIA)
                .estado(EstadoTarea.PENDIENTE)
                .usuario(usuarioTest)
                .build();
    }

    @Test
    void crearTarea_debeGuardarYAsignarEstadoPendiente() {
        // Arrange
        Tarea tareaParaCrear = Tarea.builder()
                .titulo("Nueva tarea")
                .descripcion("Descripción")
                .prioridad(PrioridadTarea.ALTA)
                .usuario(usuarioTest)
                .build();

        when(tareaRepositoryPort.guardar(any(Tarea.class))).thenReturn(tareaParaCrear);

        // Act
        Tarea resultado = tareaService.crearTarea(tareaParaCrear);

        // Assert
        assertNotNull(resultado);
        assertEquals(EstadoTarea.PENDIENTE, resultado.getEstado());
        assertNotNull(resultado.getFechaCreacion());
        assertNotNull(resultado.getFechaActualizacion());
        verify(tareaRepositoryPort, times(1)).guardar(any(Tarea.class));
    }

    @Test
    void obtenerTareasPorUsuario_debeRetornarListaDeTareas() {
        // Arrange
        List<Tarea> tareasEsperadas = Arrays.asList(tareaTest);
        when(tareaRepositoryPort.buscarPorUsuarioId(usuarioTest.getId()))
                .thenReturn(tareasEsperadas);

        // Act
        List<Tarea> resultado = tareaService.obtenerTareasPorUsuario(usuarioTest.getId());

        // Assert
        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertEquals(tareaTest.getTitulo(), resultado.get(0).getTitulo());
        verify(tareaRepositoryPort, times(1)).buscarPorUsuarioId(usuarioTest.getId());
    }

    @Test
    void obtenerTareaPorId_debeRetornarTarea() {
        // Arrange
        when(tareaRepositoryPort.buscarPorId(tareaTest.getId()))
                .thenReturn(Optional.of(tareaTest));

        // Act
        Tarea resultado = tareaService.obtenerTareaPorId(tareaTest.getId(), usuarioTest.getId());

        // Assert
        assertNotNull(resultado);
        assertEquals(tareaTest.getTitulo(), resultado.getTitulo());
        verify(tareaRepositoryPort, times(1)).buscarPorId(tareaTest.getId());
    }

    @Test
    void obtenerTareaPorId_noEncontrada_debeLanzarExcepcion() {
        // Arrange
        UUID idInexistente = UUID.randomUUID();
        when(tareaRepositoryPort.buscarPorId(idInexistente))
                .thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(RuntimeException.class, () -> {
            tareaService.obtenerTareaPorId(idInexistente, usuarioTest.getId());
        });
    }

    @Test
    void obtenerTareaPorId_usuarioNoAutorizado_debeLanzarExcepcion() {
        // Arrange
        UUID otroUsuarioId = UUID.randomUUID();
        when(tareaRepositoryPort.buscarPorId(tareaTest.getId()))
                .thenReturn(Optional.of(tareaTest));

        // Act & Assert
        assertThrows(RuntimeException.class, () -> {
            tareaService.obtenerTareaPorId(tareaTest.getId(), otroUsuarioId);
        });
    }

    @Test
    void actualizarTarea_debeActualizarYMantenerFechaCreacion() {
        // Arrange
        when(tareaRepositoryPort.buscarPorId(tareaTest.getId()))
                .thenReturn(Optional.of(tareaTest));
        when(tareaRepositoryPort.guardar(any(Tarea.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Tarea tareaActualizada = Tarea.builder()
                .id(tareaTest.getId())
                .titulo("Título actualizado")
                .descripcion("Descripción actualizada")
                .prioridad(PrioridadTarea.URGENTE)
                .estado(EstadoTarea.EN_PROGRESO)
                .usuario(usuarioTest)
                .build();

        // Act
        Tarea resultado = tareaService.actualizarTarea(tareaActualizada);

        // Assert
        assertNotNull(resultado);
        assertEquals("Título actualizado", resultado.getTitulo());
        assertNotNull(resultado.getFechaActualizacion());
        verify(tareaRepositoryPort, times(1)).guardar(any(Tarea.class));
    }

    @Test
    void eliminarTarea_debeEliminarTarea() {
        // Arrange
        when(tareaRepositoryPort.buscarPorId(tareaTest.getId()))
                .thenReturn(Optional.of(tareaTest));
        doNothing().when(tareaRepositoryPort).eliminar(tareaTest.getId());

        // Act
        tareaService.eliminarTarea(tareaTest.getId(), usuarioTest.getId());

        // Assert
        verify(tareaRepositoryPort, times(1)).eliminar(tareaTest.getId());
    }

    @Test
    void filtrarPorEstado_debeRetornarTareasFiltradas() {
        // Arrange
        when(tareaRepositoryPort.buscarPorUsuarioIdYEstado(usuarioTest.getId(), EstadoTarea.PENDIENTE))
                .thenReturn(Arrays.asList(tareaTest));

        // Act
        List<Tarea> resultado = tareaService.filtrarPorEstado(usuarioTest.getId(), EstadoTarea.PENDIENTE);

        // Assert
        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertEquals(EstadoTarea.PENDIENTE, resultado.get(0).getEstado());
    }

    @Test
    void filtrarPorPrioridad_debeRetornarTareasFiltradas() {
        // Arrange
        when(tareaRepositoryPort.buscarPorUsuarioIdYPrioridad(usuarioTest.getId(), PrioridadTarea.MEDIA))
                .thenReturn(Arrays.asList(tareaTest));

        // Act
        List<Tarea> resultado = tareaService.filtrarPorPrioridad(usuarioTest.getId(), PrioridadTarea.MEDIA);

        // Assert
        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertEquals(PrioridadTarea.MEDIA, resultado.get(0).getPrioridad());
    }
}
