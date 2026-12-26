package bo.backend.backend_spring.menus.dto;

import java.util.List;

import bo.backend.backend_spring.procesos.dto.ProcesoDto;

public record MenuDto(
        Integer codm,
        String nombre,
        List<ProcesoDto> procesos) {
}
