package com.saul.veterinaria.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {
    // Configuración de la conexión
    private static final String URL = "jdbc:postgresql://localhost:5432/veterinaria_db";
    private static final String USER = "postgres";
    private static final String PASSWORD = "12345";

    public static Connection obtenerConexion() {
        try {
            // Intentamos conectar usando el Driver que bajó Maven
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (   SQLException e) {
            // Aplicando tu punto 1: Manejo de Excepciones
            System.err.println("Error al conectar a la base de datos: " + e.getMessage());
            return null;
        }
    }
}
