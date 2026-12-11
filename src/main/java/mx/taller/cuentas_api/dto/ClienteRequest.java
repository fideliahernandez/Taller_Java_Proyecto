package mx.taller.cuentas_api.dto;

//esta clase representa la estructura de la solicitud para crear o actualizar un cliente
public class ClienteRequest {

    private String nombre;
    private String correo;
    private Boolean activo;
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public Boolean getActivo() { return activo; }
    public void setActivo(Boolean activo) { this.activo = activo; }
}