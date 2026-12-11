package bo.backend.backend_spring.mepro.model;

import bo.backend.backend_spring.menus.model.MenuModel;
import bo.backend.backend_spring.procesos.model.ProcesosModel;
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
@Table(name = "mepro")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MeproModel {
    @EmbeddedId
    private MeproId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("codp")
    @JoinColumn(name = "codp", nullable = false)
    private ProcesosModel proceso;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("codm")
    @JoinColumn(name = "codm", nullable = false)
    private MenuModel menu;
}
