package bo.backend.backend_spring.usuarios.model;

import java.util.ArrayList;
import java.util.List;

import bo.backend.backend_spring.general.model.GeneralModel;
import bo.backend.backend_spring.personal.model.PersonalModel;
import bo.backend.backend_spring.usurol.model.UsurolModel;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "usuarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioModel {
    @Id
    @Column(name = "login", nullable = false, length = 10)
    private String login;

    @Column(name = "estado", nullable = false)
    private Integer estado;

    @Column(name = "password", nullable = false, length = 100)
    private String password;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "codp", nullable = false, unique = true)
    private PersonalModel personal;

    @Getter(AccessLevel.NONE)
    @OneToMany(mappedBy = "usuario")
    private List<UsurolModel> usuarioRoles = new ArrayList<>();

    @Getter(AccessLevel.NONE)
    @OneToMany(mappedBy = "usuario", fetch = FetchType.LAZY)
    private List<GeneralModel> generales = new ArrayList<>();
}
