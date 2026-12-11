package bo.backend.backend_spring.usurol.model;

import bo.backend.backend_spring.roles.model.RolesModel;
import bo.backend.backend_spring.usuarios.model.UsuarioModel;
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
@Table(name = "usurol")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsurolModel {
    @EmbeddedId
    private UsurolId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("codr")
    @JoinColumn(name = "codr", nullable = false)
    private RolesModel rol;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("login")
    @JoinColumn(name = "login", nullable = false)
    private UsuarioModel usuario;
}
