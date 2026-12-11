package bo.backend.backend_spring.procesos.model;

import java.util.ArrayList;
import java.util.List;

import bo.backend.backend_spring.mepro.model.MeproModel;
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
@Table(name = "procesos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProcesosModel {
    @Id
    @Column(name = "codp", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codp;

    @Column(name = "nombre", nullable = false, length = 40)
    private String nombre;

    @Column(name = "enlace", nullable = false, length = 40)
    private String enlace;

    @Column(name = "ayuda", length = 50)
    private String ayuda;

    @Column(name = "estado", nullable = false)
    private Integer estado;

    @Getter(AccessLevel.NONE)
    @OneToMany(mappedBy = "proceso")
    private List<MeproModel> procesosMenu = new ArrayList<>();
}
