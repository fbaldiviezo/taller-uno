package bo.backend.backend_spring.menus.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import bo.backend.backend_spring.menus.model.MenuModel;

public interface MenuRepository extends JpaRepository<MenuModel, Integer> {
    @Query(value = """
            SELECT m.* FROM menus m
            INNER JOIN rolme rm ON m.codm = rm.codm
            WHERE rm.codr = :codr AND m.estado = 1
            ORDER BY m.codm
            """, nativeQuery = true)
    List<MenuModel> findActiveMenusByRol(@Param("codr") Integer codr);
}
