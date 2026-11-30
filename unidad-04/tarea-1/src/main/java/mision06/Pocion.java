package mision06;

import java.util.Objects;

/**
 * Representa una poción del videojuego.
 *
 * @author admugo
 * @version 1.0.1
 */
public class Pocion {
    private final String nombre;
    private int dosis;

    /**
     * Constructor por defecto.
     */
    public Pocion() {
        this.nombre = "";
    }

    /**
     * Constructor de la clase.
     *
     * @param nombre String nombre de la pocion
     * @param dosis int cantidad inicial de dosis entre 1 y 5
     * @throws IllegalArgumentException si el nombre es nulo o vacio o la dosis no es valida
     */
    public Pocion(String nombre, int dosis) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (dosis < 1 || dosis > 5) {
            throw new IllegalArgumentException("La dosis debe estar entre 1 y 5");
        }
        this.nombre = nombre;
        this.dosis = dosis;
    }

    /**
     * Funcion que consume una dosis si queda alguna y devuelve los puntos recuperados.
     *
     * @return int puntos de vida recuperados
     */
    public int beber() {
        if (dosis == 0) {
            return 0;
        }
        dosis--;
        return 25;
    }

    @Override
    public String toString() {
        return nombre + " | dosis: " + dosis;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Pocion pocion = (Pocion) o;
        return Objects.equals(nombre, pocion.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nombre);
    }
}