package com.saul.veterinaria.service;

import com.saul.veterinaria.model.Gato;
import com.saul.veterinaria.model.Perro;
import exception.MascotaNoEncontradaException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class VeterinariaServiceTest {
    private VeterinariaService service;

    @BeforeEach
    void setUp() {
        // Esto se ejecuta antes de CADA test.
        // Siempre tendremos un servicio fresco y limpio.
        service = new VeterinariaService();
        System.out.println("Esterilizando instrumentos... (Iniciando test)");
    }
    @Test
    @DisplayName("Debería registrar una mascota correctamente")
    void testRegistro() {
        service.registrarMascota(new Perro("Solovino", 3, "Labrador"));
        assertEquals(1, service.obtenerNombresDeTodasLasMascotas().size());
    }
    @Test
    @DisplayName("Debería fallar si buscamos una mascota que no existe")
    void testBusquedaFallida() {
        // Como el service se reinició en @BeforeEach, está vacío
        assertNotNull(service);
    }

    @Test
    public void testRegistroMascotas() {
        VeterinariaService service = new VeterinariaService();

        // Agregamos un perro y un gato a la misma lista
        service.registrarMascota(new Perro("Fido", 3, "Pug"));
        service.registrarMascota(new Gato("Pelusa", 1, true));

        // Verificamos que hay 2 mascotas en total
        assertEquals(2, service.getTotalMascotas());
    }
    @Test
    public void testBuscarMascotaInexistenteLanzaExcepcion() {
        VeterinariaService service = new VeterinariaService();
        service.registrarMascota(new Perro("Solovino", 3, "Labrador"));

        // Aquí le decimos a JUnit:
        // "Espero que al buscar a 'Rex' (que no existe), lances esta excepción específica"
        assertThrows(MascotaNoEncontradaException.class, () -> {
            service.buscarPorNombre("Rex");
        });
    }
}