
package com.mycompany.login.logica;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;


@Entity
public class Usuario implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private int id_usuario;
    private String nombreUsuario;
    private String contrasenia;
    @ManyToOne
    @JoinColumn(name="fk_rol")
    private Rol unrol;

    public Usuario() {
    }

    public Usuario(String nombreUsuario, String contrasenia, Rol unrol) {
        this.nombreUsuario = nombreUsuario;
        this.contrasenia = contrasenia;
        this.unrol = unrol;
    }

    public Rol getUnrol() {
        return unrol;
    }

    public void setUnrol(Rol unrol) {
        this.unrol = unrol;
    }



    public int getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(int id_usuario) {
        this.id_usuario = id_usuario;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }
    
    
    
    
    
    
}
