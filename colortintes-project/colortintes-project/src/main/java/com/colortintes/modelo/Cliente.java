package com.colortintes.modelo;
import java.util.Date;
/** Entidad Cliente @author Kimberly Bustos */
public class Cliente {
    private int idCliente;
    private String nombre, apellido, telefono, email, direccion;
    private Date fechaRegistro;
    public Cliente() {}
    public int getIdCliente(){return idCliente;} public void setIdCliente(int v){idCliente=v;}
    public String getNombre(){return nombre;} public void setNombre(String v){nombre=v;}
    public String getApellido(){return apellido;} public void setApellido(String v){apellido=v;}
    public String getTelefono(){return telefono;} public void setTelefono(String v){telefono=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;}
    public String getDireccion(){return direccion;} public void setDireccion(String v){direccion=v;}
    public Date getFechaRegistro(){return fechaRegistro;} public void setFechaRegistro(Date v){fechaRegistro=v;}
}
