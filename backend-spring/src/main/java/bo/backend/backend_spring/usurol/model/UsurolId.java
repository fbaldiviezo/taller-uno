package bo.backend.backend_spring.usurol.model;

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
public class UsurolId implements Serializable {
    @Column(name = "codr")
    private Integer codr;

    @Column(name = "login", nullable = false, length = 10)
    private String login;
}
