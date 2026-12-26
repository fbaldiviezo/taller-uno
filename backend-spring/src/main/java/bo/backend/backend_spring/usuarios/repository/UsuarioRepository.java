package bo.backend.backend_spring.usuarios.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.backend.backend_spring.usuarios.model.UsuarioModel;

public interface UsuarioRepository extends JpaRepository<UsuarioModel, String> {
    Optional<UsuarioModel> findByPersonal_Codp(Integer codp);

    Optional<UsuarioModel> findByLoginAndEstado(String login, Integer estado);
}
