package bo.backend.backend_spring.datos.model;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class DatosId implements Serializable {
    @Column(name = "codp", nullable = false)
    private Integer codp;

    @Column(name = "cedula", nullable = false, length = 10)
    private String cedula;
}
