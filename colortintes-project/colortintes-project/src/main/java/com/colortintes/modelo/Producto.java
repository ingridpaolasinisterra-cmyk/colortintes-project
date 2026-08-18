package com.colortintes.modelo;
/** Entidad Producto @author Kimberly Bustos */
public class Producto {
    private int idProducto;
    private String nombre, marca, color;
    private double precioUnitario;
    private int idCategoria, idProveedor;
    public Producto() {}
    public Producto(String n, String m, String c, double p, int cat, int prov) {
        this.nombre=n; this.marca=m; this.color=c; this.precioUnitario=p; this.idCategoria=cat; this.idProveedor=prov;
    }
    public int getIdProducto(){return idProducto;} public void setIdProducto(int v){idProducto=v;}
    public String getNombre(){return nombre;} public void setNombre(String v){nombre=v;}
    public String getMarca(){return marca;} public void setMarca(String v){marca=v;}
    public String getColor(){return color;} public void setColor(String v){color=v;}
    public double getPrecioUnitario(){return precioUnitario;} public void setPrecioUnitario(double v){precioUnitario=v;}
    public int getIdCategoria(){return idCategoria;} public void setIdCategoria(int v){idCategoria=v;}
    public int getIdProveedor(){return idProveedor;} public void setIdProveedor(int v){idProveedor=v;}
    @Override public String toString(){return "Producto{id="+idProducto+", nombre='"+nombre+"', precio="+precioUnitario+"}";}
}
