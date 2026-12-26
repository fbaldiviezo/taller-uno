package bo.backend.backend_spring.shared.fecha;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/api/tiempo")
public class FechaController {
    public record FechaActualResponse(
            Instant timestampUtc,
            LocalDate fechaLocal) {
    }

    @GetMapping("/actual")
    public FechaActualResponse obtenerFechaActual() {
        return new FechaActualResponse(Instant.now(), LocalDate.now(ZoneId.of("America/La_Paz")));
    }

}
