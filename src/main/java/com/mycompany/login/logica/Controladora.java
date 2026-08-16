package com.mycompany.login.logica;

import com.mycompany.login.persistencia.ControladoraPersistencia;
import java.util.List;

public class Controladora {

    ControladoraPersistencia controlPersis = new ControladoraPersistencia();

    public Usuario validarUsuario(String usuario, String contrasenia) {
        // String mensaje="";
        Usuario usr= null;
        List<Usuario> listaUsuarios = controlPersis.traerUsuarios();
        for (Usuario usu : listaUsuarios) {
            if (usu.getNombreUsuario().equals(usuario)) {
                if (usu.getContrasenia().equals(contrasenia)) {
                    // mensaje="Usuario y contraseña correctos. Bienvenido";
                    usr = usu;
                    return usr;
                } //Si la contraseña no es correcta
                else {
                    //mensaje="Contraseña incorrecta";
                    usr = null;
                    return usr;
                }
            } else {
                //mensaje="Usuario no encontrado";
                 usr = null;
                 //return usr;
            }
        }
        return usr;
    }

    public List<Usuario> traerUsuarios() {
       return controlPersis.traerUsuarios();
    }

    public List<Rol> traerRoles() {
       return controlPersis.traerRoles();
    }

    public void crearUsuario(String usuario, String contra, String rolRecibido) {
        Usuario usu = new Usuario();
        usu.setNombreUsuario(usuario);
        usu.setContrasenia(contra);
        
        Rol rol = new Rol();
        rol= this.traerRol(rolRecibido);
        if (rol!=null) {
          usu.setUnrol(rol);  
        }
        
        controlPersis.crearUsuario(usu);
    }

    private Rol traerRol(String rolRecibido) {
     List<Rol> listaRoles = controlPersis.traerRoles();
     
     for(Rol rol:listaRoles){
         if(rol.getNombreRol().equals(rolRecibido)){
         return rol;
         }
     }
     return null;
    }

    public void borrarUsuario(int id_usuario) {
        controlPersis.borrarUsuario(id_usuario);
    }

    public Usuario traerUsuario(int id_usuario) {
        return controlPersis.traerUsuario(id_usuario);
       }

    public void editarUsuario(Usuario usu, String usuario, String contra, String rolRecibido) {
        usu.setNombreUsuario(usuario);
        usu.setContrasenia(contra);
        
        Rol rol = new Rol();
        rol= this.traerRol(rolRecibido);
        if (rol!=null) {
          usu.setUnrol(rol);  
        } 
        controlPersis.editarUsuario(usu);
    }

}
