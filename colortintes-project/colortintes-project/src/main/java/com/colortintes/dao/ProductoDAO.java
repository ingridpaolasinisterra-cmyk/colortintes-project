package com.colortintes.dao;
import com.colortintes.config.ConexionBD;
import com.colortintes.modelo.Producto;
import java.sql.*;
import java.util.*;
/** CRUD de Producto con JDBC @author Kimberly Bustos */
public class ProductoDAO {
    public boolean insertar(Producto p) {
        String sql="INSERT INTO producto(nombre,marca,color,precio_unitario,id_categoria,id_proveedor) VALUES(?,?,?,?,?,?)";
        try(Connection c=ConexionBD.obtenerConexion(); PreparedStatement ps=c.prepareStatement(sql)){
            ps.setString(1,p.getNombre()); ps.setString(2,p.getMarca()); ps.setString(3,p.getColor());
            ps.setDouble(4,p.getPrecioUnitario()); ps.setInt(5,p.getIdCategoria()); ps.setInt(6,p.getIdProveedor());
            return ps.executeUpdate()>0;
        }catch(SQLException e){System.err.println("Error insertar: "+e.getMessage()); return false;}
    }
    public List<Producto> listarTodos() {
        List<Producto> lista=new ArrayList<>();
        try(Connection c=ConexionBD.obtenerConexion(); Statement st=c.createStatement();
            ResultSet rs=st.executeQuery("SELECT * FROM producto ORDER BY nombre")){
            while(rs.next()){Producto p=new Producto(); p.setIdProducto(rs.getInt("id_producto"));
            p.setNombre(rs.getString("nombre")); p.setMarca(rs.getString("marca"));
            p.setColor(rs.getString("color")); p.setPrecioUnitario(rs.getDouble("precio_unitario"));
            p.setIdCategoria(rs.getInt("id_categoria")); p.setIdProveedor(rs.getInt("id_proveedor"));
            lista.add(p);}
        }catch(SQLException e){System.err.println("Error listar: "+e.getMessage());}
        return lista;
    }
    public Producto buscarPorId(int id) {
        try(Connection c=ConexionBD.obtenerConexion();
            PreparedStatement ps=c.prepareStatement("SELECT * FROM producto WHERE id_producto=?")){
            ps.setInt(1,id); ResultSet rs=ps.executeQuery();
            if(rs.next()){Producto p=new Producto(); p.setIdProducto(rs.getInt("id_producto"));
            p.setNombre(rs.getString("nombre")); p.setMarca(rs.getString("marca"));
            p.setColor(rs.getString("color")); p.setPrecioUnitario(rs.getDouble("precio_unitario"));
            p.setIdCategoria(rs.getInt("id_categoria")); p.setIdProveedor(rs.getInt("id_proveedor")); return p;}
        }catch(SQLException e){System.err.println("Error buscar: "+e.getMessage());}
        return null;
    }
    public boolean actualizar(Producto p) {
        String sql="UPDATE producto SET nombre=?,marca=?,color=?,precio_unitario=?,id_categoria=?,id_proveedor=? WHERE id_producto=?";
        try(Connection c=ConexionBD.obtenerConexion(); PreparedStatement ps=c.prepareStatement(sql)){
            ps.setString(1,p.getNombre()); ps.setString(2,p.getMarca()); ps.setString(3,p.getColor());
            ps.setDouble(4,p.getPrecioUnitario()); ps.setInt(5,p.getIdCategoria()); ps.setInt(6,p.getIdProveedor());
            ps.setInt(7,p.getIdProducto()); return ps.executeUpdate()>0;
        }catch(SQLException e){System.err.println("Error actualizar: "+e.getMessage()); return false;}
    }
    public boolean eliminar(int id) {
        try(Connection c=ConexionBD.obtenerConexion();
            PreparedStatement ps=c.prepareStatement("DELETE FROM producto WHERE id_producto=?")){
            ps.setInt(1,id); return ps.executeUpdate()>0;
        }catch(SQLException e){System.err.println("Error eliminar: "+e.getMessage()); return false;}
    }
}
