package bo.backend.backend_spring.roles.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import bo.backend.backend_spring.roles.model.RolesModel;

public interface RolRepository extends JpaRepository<RolesModel, Integer> {
    @Query(value = """
            SELECT r.* from roles r
            INNER JOIN usurol ur ON r.codr = ur.codr
            WHERE ur.login = :login AND r.estado = 1
            ORDER BY r.nombre
            """, nativeQuery = true)
    List<RolesModel> findActiveRolesByLogin(@Param("login") String login);
}
