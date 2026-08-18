package com.colortintes.config;
import java.sql.*;
/**
 * Conexión a la base de datos MySQL - ColorTintes
 * @author Kimberly Bustos - SENA ADSO Ficha 228118
 */
public class ConexionBD {
    private static final String URL = "jdbc:mysql://localhost:3306/colortintes_db";
    private static final String USUARIO = "root";
    private static final String CONTRASENA = "root";

    public static Connection obtenerConexion() throws SQLException {
        try { Class.forName("com.mysql.cj.jdbc.Driver"); }
        catch (ClassNotFoundException e) { throw new SQLException("Driver no encontrado"); }
        return DriverManager.getConnection(URL, USUARIO, CONTRASENA);
    }
    public static void cerrarConexion(Connection c) {
        if (c != null) { try { c.close(); } catch (SQLException e) { e.printStackTrace(); } }
    }
}
