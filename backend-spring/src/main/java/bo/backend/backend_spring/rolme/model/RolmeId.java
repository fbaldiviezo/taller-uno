package bo.backend.backend_spring.rolme.model;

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
public class RolmeId implements Serializable {
    @Column(name = "codm")
    private Integer codm;

    @Column(name = "codr")
    private Integer codr;
}
