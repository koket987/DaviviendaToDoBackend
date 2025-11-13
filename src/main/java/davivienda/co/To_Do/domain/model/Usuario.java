package davivienda.co.To_Do.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {
    private UUID id;
    private String email;
    private String nombre;
    private String entraIdUserId;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaActualizacion;
    private List<Tarea> tareas;
}