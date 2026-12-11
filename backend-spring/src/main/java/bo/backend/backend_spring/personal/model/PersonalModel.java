package bo.backend.backend_spring.personal.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import bo.backend.backend_spring.datos.model.DatosModel;
import bo.backend.backend_spring.usuarios.model.UsuarioModel;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "personal")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PersonalModel {
    @Id
    @Column(name = "codp", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codp;

    @Column(name = "nombre", nullable = false, length = 40)
    private String nombre;

    @Column(name = "ap", length = 40)
    private String ap;

    @Column(name = "am", length = 40)
    private String am;

    @Column(name = "estado", nullable = false)
    private Integer estado;

    @Column(name = "fnac", nullable = false)
    private LocalDate fnac;

    @Column(name = "ecivil", nullable = false, length = 1)
    private String ecivil;

    @Column(name = "genero", nullable = false, length = 1)
    private String genero;

    @Column(name = "direc", length = 50)
    private String direc;

    @Column(name = "telf", length = 20)
    private String telf;

    @Column(name = "tipo", nullable = false, length = 1)
    private String tipo;

    @Column(name = "foto", length = 30)
    private String foto;

    @OneToOne(mappedBy = "personal", fetch = FetchType.LAZY)
    private UsuarioModel ususario;

    @OneToMany(mappedBy = "personal", fetch = FetchType.LAZY)
    private List<DatosModel> datos = new ArrayList<>();
}
