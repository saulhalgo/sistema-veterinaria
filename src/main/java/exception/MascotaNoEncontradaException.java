package exception;

public class MascotaNoEncontradaException extends RuntimeException {

    public MascotaNoEncontradaException(String nombre) {
        // Pasamos el mensaje al padre
        super("La mascota con nombre '" + nombre + "' no existe en el sistema.");
    }

}
