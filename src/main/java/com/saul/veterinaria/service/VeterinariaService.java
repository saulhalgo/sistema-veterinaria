package com.saul.veterinaria.service;

import com.saul.veterinaria.model.Mascota;
import exception.MascotaNoEncontradaException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class VeterinariaService {
    private Map<String, Mascota> inventarioMascotas;

    public VeterinariaService() {
        this.inventarioMascotas = new HashMap<>();
    }

    public void registrarMascota(Mascota mascota){
        this.inventarioMascotas.put(mascota.getNombre(), mascota);
    }
    public int getTotalMascotas(){
        return this.inventarioMascotas.size();
    }

    public Mascota buscarPorNombre(String nombre) {
        Mascota encontrada = this.inventarioMascotas.get(nombre);

        if (encontrada == null) {
            // Lanzamos nuestra propia excepción personalizada
            throw new MascotaNoEncontradaException(nombre);
        }

        return encontrada;
    }
    public void hacerQueTodosCanten(){
        for (Mascota m : inventarioMascotas.values()){
            System.out.println(m.getNombre()+"dice "+ m.hacerSonido());
        }
    }
    public List<Mascota> obtenerMascotasMayoresA(int edadMinima) {
        return inventarioMascotas.values().stream()
                .filter(m -> m.getEdad() > edadMinima) // Lambda: "Si edad > edadMinima, pasa"
                .collect(Collectors.toList());        // Cerramos el flujo
    }

    public List<String> obtenerNombresDeTodasLasMascotas() {
        return inventarioMascotas.values().stream()
                .map(m -> m.getNombre()) // Transformamos: "De la mascota, solo dame su nombre"
                .collect(Collectors.toList());
    }
}
