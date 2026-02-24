package com.saul.veterinaria.model;

public abstract class Mascota {
    private String nombre;
    private int edad;

    public Mascota(String nombre, int edad) {
        this.nombre = nombre;
        if (edad<0){
            // Manejo de errores básico: No permitimos edades imposibles
            throw new IllegalArgumentException("La edad no puede ser negativa");
        }
        this.edad=edad;
    }
    public abstract String hacerSonido();

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }
}
