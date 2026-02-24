package com.saul.veterinaria.model;

public class Perro extends Mascota {
    private String raza;
    public Perro(String nombre, int edad,String raza) {
        super(nombre, edad);
        this.raza=raza;
    }

    @Override
    public String hacerSonido() {
        return "¡Guau, guau!";
    }

    public String getRaza() {
        return raza;
    }


}
