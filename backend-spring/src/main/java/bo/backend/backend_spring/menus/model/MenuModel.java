package bo.backend.backend_spring.menus.model;

import java.util.ArrayList;
import java.util.List;

import bo.backend.backend_spring.mepro.model.MeproModel;
import bo.backend.backend_spring.rolme.model.RolmeModel;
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
@Table(name = "menus")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MenuModel {
    @Id
    @Column(name = "codm", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codm;

    @Column(name = "nombre", nullable = false, length = 40)
    private String nombre;

    @Column(name = "estado", nullable = false)
    private Integer estado;

    @Getter(AccessLevel.NONE)
    @OneToMany(mappedBy = "menu")
    private List<MeproModel> menuProcesos = new ArrayList<>();

    @Getter(AccessLevel.NONE)
    @OneToMany(mappedBy = "menu")
    private List<RolmeModel> menuRoles = new ArrayList<>();
}
