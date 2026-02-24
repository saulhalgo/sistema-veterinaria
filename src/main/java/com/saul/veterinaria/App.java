package com.saul.veterinaria;

import com.saul.veterinaria.model.Mascota;
import com.saul.veterinaria.model.Perro;
import com.saul.veterinaria.repository.MascotaDAO;

public class App {
    public static void main(String[] args) {
        MascotaDAO dao = new MascotaDAO();

        // 1. UPDATE: Luna cumplió años
        System.out.println("Actualizando edad de Luna...");
        dao.actualizarEdad("Luna", 6);

        // 2. READ: Verificamos el cambio
        Mascota recuperada = dao.buscarPorNombre("Luna");
        if (recuperada != null) {
            System.out.println("Nueva edad de " + recuperada.getNombre() + ": " + recuperada.getEdad());
        }

        // 3. DELETE: Borramos a Luna (solo para probar)
        System.out.println("Eliminando a Luna...");
        dao.eliminarMascota("Luna");
    }
}