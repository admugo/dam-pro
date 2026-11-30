package mision08;

import java.util.Objects;

/**
 * Representa un cofre del videojuego.
 *
 * @author admugo
 * @version 1.0.1
 */
public class Cofre {
    private final String nombre;
    private int monedas;
    private boolean abierto;

    /**
     * Constructor por defecto.
     */
    public Cofre() {
        this.nombre = "";
    }

    /**
     * Constructor de la clase.
     *
     * @param nombre String nombre del cofre
     * @param monedas int cantidad de monedas que guarda (mayor que 0)
     * @throws IllegalArgumentException si el nombre es nulo o vacio o las monedas no son positivas
     */
    public Cofre(String nombre, int monedas) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (monedas <= 0) {
            throw new IllegalArgumentException("Monedas no válido");
        }
        this.nombre = nombre;
        this.monedas = monedas;
        this.abierto = false;
    }

    /**
     * Funcion que abre el cofre si no estaba abierto y devuelve las monedas.
     *
     * @return int monedas obtenidas o 0 si ya estaba abierto
     */
    public int abrir() {
        if (abierto) {
            return 0;
        }
        abierto = true;
        return monedas;
    }

    @Override
    public String toString() {
        return nombre + " | monedas: " + monedas + " | abierto: " + abierto;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Cofre cofre = (Cofre) o;
        return Objects.equals(nombre, cofre.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nombre);
    }
}