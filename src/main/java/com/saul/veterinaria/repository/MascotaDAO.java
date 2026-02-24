package com.saul.veterinaria.repository;

import com.saul.veterinaria.config.ConexionDB;
import com.saul.veterinaria.model.Gato;
import com.saul.veterinaria.model.Mascota;
import com.saul.veterinaria.model.Perro;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class MascotaDAO {

    public void guardar(Mascota mascota) {
        String sql = "INSERT INTO mascotas (id, nombre, edad, tipo, raza_o_indoor) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, mascota.getNombre()); // En un sistema real usaríamos el ID generado
            pstmt.setString(2, mascota.getNombre());
            pstmt.setInt(3, mascota.getEdad());

            // Determinamos el tipo y el atributo especial
            if (mascota instanceof Perro) {
                pstmt.setString(4, "Perro");
                pstmt.setString(5, ((Perro) mascota).getRaza());
            } else if (mascota instanceof Gato) {
                pstmt.setString(4, "Gato");
                pstmt.setString(5, String.valueOf(((Gato) mascota).isEsIndoor()));
            }

            pstmt.executeUpdate();
            System.out.println("Mascota guardada en la base de datos con éxito.");

        } catch (SQLException e) {
            System.err.println("Error al guardar la mascota: " + e.getMessage());
        }
    }
    public Mascota buscarPorNombre(String nombreABuscar) {
        String sql = "SELECT * FROM mascotas WHERE nombre = ?";

        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, nombreABuscar);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                // Sacamos los datos de las columnas de SQL
                String nombre = rs.getString("nombre");
                int edad = rs.getInt("edad");
                String tipo = rs.getString("tipo");
                String atributoEspecial = rs.getString("raza_o_indoor");

                // Aquí ocurre la magia: convertimos SQL de nuevo a POO
                if (tipo.equals("Perro")) {
                    return new Perro(nombre, edad, atributoEspecial);
                } else {
                    return new Gato(nombre, edad, Boolean.parseBoolean(atributoEspecial));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar: " + e.getMessage());
        }
        return null; // Si no lo encuentra
    }
    public void actualizarEdad(String nombre, int nuevaEdad) {
        String sql = "UPDATE mascotas SET edad = ? WHERE nombre = ?";

        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, nuevaEdad);
            pstmt.setString(2, nombre);

            int filasAfectadas = pstmt.executeUpdate();
            if (filasAfectadas > 0) {
                System.out.println("¡Edad actualizada con éxito!");
            } else {
                System.out.println("No se encontró ninguna mascota con ese nombre.");
            }

        } catch (SQLException e) {
            System.err.println("Error al actualizar: " + e.getMessage());
        }
    }
    public void eliminarMascota(String nombre) {
        String sql = "DELETE FROM mascotas WHERE nombre = ?";

        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, nombre);

            int filasAfectadas = pstmt.executeUpdate();
            if (filasAfectadas > 0) {
                System.out.println("Mascota eliminada del sistema.");
            } else {
                System.out.println("No se encontró la mascota para eliminar.");
            }

        } catch (SQLException e) {
            System.err.println("Error al eliminar: " + e.getMessage());
        }
    }
}