package com.saul.veterinaria.config;

import java.sql.Connection;
import java.sql.SQLException;

public class PruebaConexion {
    public static void main(String[] args) {
        System.out.println("Intentando conectar a PostgreSQL...");

        try (Connection conn = ConexionDB.obtenerConexion()) {
            if (conn != null) {
                System.out.println("¡Conexión exitosa! El puente entre Java y SQL está activo.");
            }
        } catch (SQLException e) {
            System.err.println("La conexión falló: " + e.getMessage());
        }
    }
}