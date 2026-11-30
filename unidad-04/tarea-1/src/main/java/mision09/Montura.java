package mision09;

import java.util.Objects;

/**
 * Representa una montura del videojuego.
 *
 * @author admugo
 * @version 1.0.1
 */
public class Montura {
    private final String nombre;
    private int energia;

    /**
     * Constructor por defecto.
     */
    public Montura() {
        this.nombre = "";
    }

    /**
     * Constructor de la clase.
     *
     * @param nombre String nombre de la montura
     * @param energia int energia inicial entre 0 y 100
     * @throws IllegalArgumentException si el nombre es nulo o vacio o la energia esta fuera de rango
     */
    public Montura(String nombre, int energia) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (energia < 0 || energia > 100) {
            throw new IllegalArgumentException("Energia no válido");
        }
        this.nombre = nombre;
        this.energia = energia;
    }

    /**
     * Funcion que realiza un viaje si hay al menos 30 de energia, restando 30.
     *
     * @return boolean true si se pudo viajar, false si no hay suficiente energia
     */
    public boolean viajar() {
        if (energia < 30) {
            return false;
        }
        energia -= 30;
        return true;
    }

    @Override
    public String toString() {
        return nombre + " | energia: " + energia;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Montura montura = (Montura) o;
        return Objects.equals(nombre, montura.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nombre);
    }
}