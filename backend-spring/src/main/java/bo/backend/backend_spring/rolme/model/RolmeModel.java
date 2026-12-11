package bo.backend.backend_spring.rolme.model;

import bo.backend.backend_spring.menus.model.MenuModel;
import bo.backend.backend_spring.roles.model.RolesModel;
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
@Table(name = "rolme")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RolmeModel {
    @EmbeddedId
    private RolmeId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("codm")
    @JoinColumn(name = "codm", nullable = false)
    private MenuModel menu;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("codr")
    @JoinColumn(name = "codr", nullable = false)
    private RolesModel rol;
}
