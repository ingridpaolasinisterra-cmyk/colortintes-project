package com.colortintes.modelo;
import java.util.Date;
/** Entidad Pedido @author Kimberly Bustos */
public class Pedido {
    private int idPedido, idCliente;
    private Date fechaPedido;
    private String estado;
    private double total;
    public Pedido() {}
    public int getIdPedido(){return idPedido;} public void setIdPedido(int v){idPedido=v;}
    public int getIdCliente(){return idCliente;} public void setIdCliente(int v){idCliente=v;}
    public Date getFechaPedido(){return fechaPedido;} public void setFechaPedido(Date v){fechaPedido=v;}
    public String getEstado(){return estado;} public void setEstado(String v){estado=v;}
    public double getTotal(){return total;} public void setTotal(double v){total=v;}
}
