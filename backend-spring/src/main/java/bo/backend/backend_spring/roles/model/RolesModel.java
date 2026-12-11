package bo.backend.backend_spring.roles.model;

import java.util.ArrayList;
import java.util.List;

import bo.backend.backend_spring.rolme.model.RolmeModel;
import bo.backend.backend_spring.usurol.model.UsurolModel;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "roles")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RolesModel {
    @Id
    @Column(name = "codr", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codr;

    @Column(name = "nombre", nullable = false, length = 40)
    private String nombre;

    @Column(name = "estado", nullable = false)
    private Integer estado;

    @Getter(AccessLevel.NONE)
    @OneToMany(mappedBy = "rol")
    private List<RolmeModel> rolMenus = new ArrayList<>();

    @Getter(AccessLevel.NONE)
    @OneToMany(mappedBy = "rol")
    private List<UsurolModel> rolUsuarios = new ArrayList<>();
}
