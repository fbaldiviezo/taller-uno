package bo.backend.backend_spring.mepro.model;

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
public class MeproId implements Serializable {
    @Column(name = "codp")
    private Integer codp;

    @Column(name = "codm")
    private Integer codm;
}
