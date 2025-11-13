package davivienda.co.To_Do.domain.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EstadoTareaTest {

    @Test
    void estadoTarea_debeTenerTresValores() {
        EstadoTarea[] estados = EstadoTarea.values();
        assertEquals(3, estados.length);
    }

    @Test
    void estadoTarea_debePoderConvertirseDesdeString() {
        EstadoTarea pendiente = EstadoTarea.valueOf("PENDIENTE");
        EstadoTarea enProgreso = EstadoTarea.valueOf("EN_PROGRESO");
        EstadoTarea completada = EstadoTarea.valueOf("COMPLETADA");

        assertEquals(EstadoTarea.PENDIENTE, pendiente);
        assertEquals(EstadoTarea.EN_PROGRESO, enProgreso);
        assertEquals(EstadoTarea.COMPLETADA, completada);
    }

    @Test
    void estadoTarea_name_debeRetornarNombreCorrect() {
        assertEquals("PENDIENTE", EstadoTarea.PENDIENTE.name());
        assertEquals("EN_PROGRESO", EstadoTarea.EN_PROGRESO.name());
        assertEquals("COMPLETADA", EstadoTarea.COMPLETADA.name());
    }
}
