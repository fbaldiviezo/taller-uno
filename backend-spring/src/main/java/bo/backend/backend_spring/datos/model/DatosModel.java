package bo.backend.backend_spring.datos.model;

import bo.backend.backend_spring.personal.model.PersonalModel;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "datos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DatosModel {
    @EmbeddedId
    private DatosId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("codp")
    @JoinColumn(name = "codp", nullable = false)
    private PersonalModel personal;
}
