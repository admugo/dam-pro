package mision07;

import java.util.Objects;

/**
 * Representa una armadura del videojuego.
 *
 * @author admugo
 * @version 1.0.1
 */
public class Armadura {
    private final String nombre;
    private int resistencia;

    /**
     * Constructor por defecto.
     */
    public Armadura() {
        this.nombre = "";
    }

    /**
     * Constructor de la clase.
     *
     * @param nombre String nombre de la armadura
     * @param resistencia int resistencia inicial entre 0 y 100
     * @throws IllegalArgumentException si el nombre es nulo o vacio o la resistencia esta fuera de rango
     */
    public Armadura(String nombre, int resistencia) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (resistencia < 0 || resistencia > 100) {
            throw new IllegalArgumentException("Resistencia no válido");
        }
        this.nombre = nombre;
        this.resistencia = resistencia;
    }

    /**
     * Funcion que resta 20 de resistencia sin bajar de 0 y devuelve la resistencia restante.
     *
     * @return int resistencia restante de la armadura
     */
    public int recibirGolpe() {
        resistencia = Math.max(0, resistencia - 20);
        return resistencia;
    }

    @Override
    public String toString() {
        return nombre + " | resistencia: " + resistencia;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Armadura armadura = (Armadura) o;
        return Objects.equals(nombre, armadura.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nombre);
    }
}