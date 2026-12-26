package bo.backend.backend_spring.procesos.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import bo.backend.backend_spring.procesos.model.ProcesosModel;

public interface ProcesoRepositoriy extends JpaRepository<ProcesosModel, Integer> {
    @Query(value = """
            SELECT p.* FROM procesos p
            INNER JOIN mepro mp ON p.codp = mp.codp
            WHERE mp.codm = :codm AND p.estado = 1
            ORDER BY p.codp
            """, nativeQuery = true)
    List<ProcesosModel> findActiveProccesByMenu(@Param("codm") Integer codm);
}
