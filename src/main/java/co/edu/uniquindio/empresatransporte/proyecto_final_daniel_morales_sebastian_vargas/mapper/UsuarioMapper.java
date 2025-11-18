package co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.mapper;

import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.builder.UsuarioBuilder;
import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.dto.UsuarioDTO;
import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.model.Direccion;
import co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.model.Usuario;

public class UsuarioMapper {

    public static UsuarioDTO toDTO(Usuario usuario) {
        if (usuario == null) return null;
        UsuarioDTO dto = new UsuarioDTO();
        dto.setNombre(usuario.getNombre());
        dto.setCorreo(usuario.getCorreo());
        dto.setTelefono(usuario.getTelefono());
        if (usuario.getDireccion() != null) {
            dto.setCalle(usuario.getDireccion().getCalle());
            dto.setCiudad(usuario.getDireccion().getCiudad());
        }
        return dto;
    }

    public static Usuario toEntity(UsuarioDTO dto) {
        if (dto == null) return null;
        Direccion direccion = new Direccion(
                "D-" + System.currentTimeMillis(),
                0,
                dto.getCalle(),
                dto.getCiudad(),
                "0,0"
        );
        return new UsuarioBuilder()
                .nombre(dto.getNombre())
                .correo(dto.getCorreo())
                .telefono(dto.getTelefono())
                .direccion(direccion)
                .build();
    }
}
