package com.saul.veterinaria.model;

public class Gato extends Mascota{
    private boolean esIndoor;

    public Gato(String nombre, int edad,boolean esIndoor) {
        super(nombre, edad);
        this.esIndoor=esIndoor;
    }


    @Override
    public String hacerSonido() {
        return "¡Miau, miau!";
    }

    public boolean isEsIndoor() {
        return esIndoor;
    }
}
