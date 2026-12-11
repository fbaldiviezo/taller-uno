package bo.backend.backend_spring.general.model;

import bo.backend.backend_spring.usuarios.model.UsuarioModel;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "general")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GeneralModel {
    @Id
    @Column(name = "codg", nullable = false, length = 15)
    private String codg;

    @Column(name = "gestion", nullable = false)
    private Integer gestion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "login", nullable = false)
    private UsuarioModel usuario;
}
