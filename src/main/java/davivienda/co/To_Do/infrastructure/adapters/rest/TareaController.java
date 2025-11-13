package davivienda.co.To_Do.infrastructure.adapters.rest;

import davivienda.co.To_Do.domain.model.EstadoTarea;
import davivienda.co.To_Do.domain.model.PrioridadTarea;
import davivienda.co.To_Do.domain.model.Tarea;
import davivienda.co.To_Do.domain.model.Usuario;
import davivienda.co.To_Do.domain.port.incoming.TareaUseCase;
import davivienda.co.To_Do.domain.port.outgoing.UsuarioRepositoryPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/tareas")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "${cors.allowed-origins}")
public class TareaController {

    private final TareaUseCase tareaUseCase;
    private final UsuarioRepositoryPort usuarioRepositoryPort;

    @GetMapping
    public ResponseEntity<List<Tarea>> obtenerTareas(Authentication authentication) {
        String userEmail = obtenerEmailDelToken(authentication);
        log.info("GET /api/v1/tareas - Usuario: {}", userEmail);

        Usuario usuario = obtenerOCrearUsuario(userEmail);
        List<Tarea> tareas = tareaUseCase.obtenerTareasPorUsuario(usuario.getId());

        return ResponseEntity.ok(tareas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tarea> obtenerTareaPorId(
            @PathVariable UUID id,
            Authentication authentication) {
        String userEmail = obtenerEmailDelToken(authentication);
        log.info("GET /api/v1/tareas/{} - Usuario: {}", id, userEmail);

        Usuario usuario = obtenerOCrearUsuario(userEmail);
        Tarea tarea = tareaUseCase.obtenerTareaPorId(id, usuario.getId());

        return ResponseEntity.ok(tarea);
    }

    @PostMapping
    public ResponseEntity<Tarea> crearTarea(
            @RequestBody Tarea tarea,
            Authentication authentication) {
        String userEmail = obtenerEmailDelToken(authentication);
        log.info("POST /api/v1/tareas - Usuario: {}", userEmail);

        Usuario usuario = obtenerOCrearUsuario(userEmail);
        tarea.setUsuario(usuario);

        Tarea nuevaTarea = tareaUseCase.crearTarea(tarea);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevaTarea);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Tarea> actualizarTarea(
            @PathVariable UUID id,
            @RequestBody Tarea tarea,
            Authentication authentication) {
        String userEmail = obtenerEmailDelToken(authentication);
        log.info("PUT /api/v1/tareas/{} - Usuario: {}", id, userEmail);

        Usuario usuario = obtenerOCrearUsuario(userEmail);
        tarea.setId(id);
        tarea.setUsuario(usuario);

        Tarea tareaActualizada = tareaUseCase.actualizarTarea(tarea);
        return ResponseEntity.ok(tareaActualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarTarea(
            @PathVariable UUID id,
            Authentication authentication) {
        String userEmail = obtenerEmailDelToken(authentication);
        log.info("DELETE /api/v1/tareas/{} - Usuario: {}", id, userEmail);

        Usuario usuario = obtenerOCrearUsuario(userEmail);
        tareaUseCase.eliminarTarea(id, usuario.getId());

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<Tarea>> filtrarPorEstado(
            @PathVariable EstadoTarea estado,
            Authentication authentication) {
        String userEmail = obtenerEmailDelToken(authentication);
        log.info("GET /api/v1/tareas/estado/{} - Usuario: {}", estado, userEmail);

        Usuario usuario = obtenerOCrearUsuario(userEmail);
        List<Tarea> tareas = tareaUseCase.filtrarPorEstado(usuario.getId(), estado);

        return ResponseEntity.ok(tareas);
    }

    @GetMapping("/prioridad/{prioridad}")
    public ResponseEntity<List<Tarea>> filtrarPorPrioridad(
            @PathVariable PrioridadTarea prioridad,
            Authentication authentication) {
        String userEmail = obtenerEmailDelToken(authentication);
        log.info("GET /api/v1/tareas/prioridad/{} - Usuario: {}", prioridad, userEmail);

        Usuario usuario = obtenerOCrearUsuario(userEmail);
        List<Tarea> tareas = tareaUseCase.filtrarPorPrioridad(usuario.getId(), prioridad);

        return ResponseEntity.ok(tareas);
    }

    private String obtenerEmailDelToken(Authentication authentication) {
        if (authentication != null && authentication.getPrincipal() instanceof Jwt) {
            Jwt jwt = (Jwt) authentication.getPrincipal();
            String email = jwt.getClaimAsString("email");
            if (email == null || email.isEmpty()) {
                email = jwt.getClaimAsString("preferred_username");
            }
            log.debug("Email extraído del JWT: {}", email);
            return email;
        }
        throw new RuntimeException("No se pudo obtener el email del usuario");
    }

    private Usuario obtenerOCrearUsuario(String email) {
        return usuarioRepositoryPort.buscarPorEmail(email)
                .orElseGet(() -> {
                    log.info("Creando nuevo usuario con email: {}", email);
                    Usuario nuevoUsuario = Usuario.builder()
                            .email(email)
                            .nombre(email.split("@")[0])
                            .build();
                    return usuarioRepositoryPort.guardar(nuevoUsuario);
                });
    }
}
