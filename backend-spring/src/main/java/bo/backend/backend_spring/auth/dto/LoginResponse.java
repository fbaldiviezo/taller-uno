package bo.backend.backend_spring.auth.dto;

import java.util.List;

import bo.backend.backend_spring.menus.dto.MenuDto;
import bo.backend.backend_spring.roles.dto.RolDto;

public record LoginResponse(
        String login,
        Integer codp,
        String nombreCompleto,
        String tipo,
        String foto,
        List<RolDto> roles,
        List<MenuDto> menus) {

}
