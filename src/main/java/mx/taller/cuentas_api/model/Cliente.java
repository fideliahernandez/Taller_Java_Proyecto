package mx.taller.cuentas_api.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "clientes")
public class Cliente {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id; // genera la base de datos

    @Column(nullable = false)
    private String nombre;
    
    @Column(nullable = false, unique = true)
    private String correo; //correo unico del cliente

    @Column(nullable = false)
    private boolean activo = true; //indica que un cliente nuevo nace activo

    public Cliente(){

    }

    public Cliente(String nombre, String correo){
        this.nombre = nombre;
        this.correo = correo;
        this.activo = true;
    }

    public Long getId(){
        return this.id = id;
    }

    public String getNombre(){
        return this.nombre = nombre;
    }

    public String getCorreo(){
        return this.correo = correo;
    }

    public boolean isActivo(){
        return this.activo = activo;
    }


}
