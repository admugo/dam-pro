package mision10;

import java.util.Objects;

/**
 * Representa una misión del videojuego.
 *
 * @author admugo
 * @version 1.0.1
 */
public class Mision {
    private final String nombre;
    private int recompensa;
    private boolean completada;

    /**
     * Constructor por defecto.
     */
    public Mision() {
        this.nombre = "";
    }

    /**
     * Constructor de la clase.
     *
     * @param nombre String nombre de la mision
     * @param recompensa int experiencia de recompensa mayor que 0
     * @throws IllegalArgumentException si el nombre es nulo o vacio o la recompensa no es positiva
     */
    public Mision(String nombre, int recompensa) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (recompensa <= 0) {
            throw new IllegalArgumentException("Recompensa no válido");
        }
        this.nombre = nombre;
        this.recompensa = recompensa;
        this.completada = false;
    }

    /**
     * Funcion que completa la mision si no estaba completada y devuelve la recompensa.
     *
     * @return int recompensa obtenida o 0 si ya estaba completada
     */
    public int completar() {
        if (completada) {
            return 0;
        }
        completada = true;
        return recompensa;
    }

    @Override
    public String toString() {
        return nombre + " | recompensa: " + recompensa + " | completada: " + completada;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Mision mision = (Mision) o;
        return Objects.equals(nombre, mision.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nombre);
    }
}