package com.colortintes.auth;
import com.colortintes.config.ConexionBD;
import java.sql.*;
/** Servicio de autenticación con SHA-256 @author Kimberly Bustos */
public class AuthService {
    public static String[] autenticar(String usuario, String contrasena) {
        String sql = "SELECT id_usuario, nombre_usuario, rol FROM usuario WHERE nombre_usuario=? AND contrasena=SHA2(?,256) AND estado='activo'";
        try (Connection c = ConexionBD.obtenerConexion(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, usuario); ps.setString(2, contrasena);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return new String[]{rs.getString("id_usuario"), rs.getString("nombre_usuario"), rs.getString("rol")};
        } catch (SQLException e) { System.err.println("Error auth: " + e.getMessage()); }
        return null;
    }
    public static boolean registrar(String usuario, String contrasena, String rol) {
        String sql = "INSERT INTO usuario(nombre_usuario, contrasena, rol) VALUES(?, SHA2(?,256), ?)";
        try (Connection c = ConexionBD.obtenerConexion(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, usuario); ps.setString(2, contrasena); ps.setString(3, rol);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { System.err.println("Error registro: " + e.getMessage()); return false; }
    }
}
