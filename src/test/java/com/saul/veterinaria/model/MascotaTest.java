package com.saul.veterinaria.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;


public class MascotaTest {
    @Test
    public void testCrearPerroYSonido() {
        Perro miPerro = new Perro("Solovino", 3, "labrador");
        assertEquals("Solovino", miPerro.getNombre());
        assertEquals("¡Guau, guau!", miPerro.hacerSonido());
    }

    @Test
    public void testEdadNegativaLanzaError() {
        // Aquí probamos tu punto 1: Manejo de Excepciones
        // Verificamos que si ponemos -1, el programa realmente lance el error
        assertThrows(IllegalArgumentException.class, () -> {
            new Perro("Error", -1, "Mestizo");
        });
    }

    @Test
    public void testCrearGatoSonido() {
        Gato miGato = new Gato("Michi", 2, true);
        assertEquals("Michi", miGato.getNombre());
        assertEquals("¡Miau, miau!", miGato.hacerSonido());
    }

    @Test
    public void testGatoEdadInvalida() {
        // Aquí es donde verificamos que el "throw new IllegalArgumentException"
        // que pusimos en el padre (Mascota) realmente funciona para los hijos.
        assertThrows(IllegalArgumentException.class, () -> {
            new Gato("GatoMalo", -5, false);
        });
    }
}
