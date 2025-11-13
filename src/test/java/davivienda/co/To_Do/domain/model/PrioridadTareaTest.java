package davivienda.co.To_Do.domain.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PrioridadTareaTest {

    @Test
    void prioridadTarea_debeTenerCuatroValores() {
        PrioridadTarea[] prioridades = PrioridadTarea.values();
        assertEquals(4, prioridades.length);
    }

    @Test
    void prioridadTarea_debePoderConvertirseDesdeString() {
        PrioridadTarea baja = PrioridadTarea.valueOf("BAJA");
        PrioridadTarea media = PrioridadTarea.valueOf("MEDIA");
        PrioridadTarea alta = PrioridadTarea.valueOf("ALTA");
        PrioridadTarea urgente = PrioridadTarea.valueOf("URGENTE");

        assertEquals(PrioridadTarea.BAJA, baja);
        assertEquals(PrioridadTarea.MEDIA, media);
        assertEquals(PrioridadTarea.ALTA, alta);
        assertEquals(PrioridadTarea.URGENTE, urgente);
    }

    @Test
    void prioridadTarea_name_debeRetornarNombreCorrecto() {
        assertEquals("BAJA", PrioridadTarea.BAJA.name());
        assertEquals("MEDIA", PrioridadTarea.MEDIA.name());
        assertEquals("ALTA", PrioridadTarea.ALTA.name());
        assertEquals("URGENTE", PrioridadTarea.URGENTE.name());
    }
}
