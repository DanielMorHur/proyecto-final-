package co.edu.uniquindio.empresatransporte.proyecto_final_daniel_morales_sebastian_vargas.dto;

public class UsuarioDTO {
    private String nombre;
    private String correo;
    private String telefono;
    private String calle;
    private String ciudad;

    public UsuarioDTO() {}

    public UsuarioDTO(String nombre, String correo, String telefono, String calle, String ciudad) {
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
        this.calle = calle;
        this.ciudad = ciudad;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getCalle() {
        return calle;
    }
    public void setCalle(String calle) {
        this.calle = calle;
    }

    public String getCiudad() {
        return ciudad;
    }
    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    @Override
    public String toString() {
        return nombre + " (" + correo + ")";
    }
}
