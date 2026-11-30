package mision03;

import java.util.Objects;

/**
 * Representa un jugador del videojuego.
 *
 * @author admugo
 * @version 1.0.1
 */
public class Jugador {
    String nombre;
    int vida;

    /**
     * Constructor por defecto.
     */
    public Jugador() {
    }

    /**
     * Constructor de la clase.
     *
     * @param nombre String nombre del jugador
     * @throws IllegalArgumentException si el nombre es nulo o vacio
     */
    public Jugador(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        this.nombre = nombre;
        this.vida = 100;
    }

    /**
     * Funcion que resta una cantidad de vida al jugador.
     *
     * @param cantidad int cantidad de danio recibido
     */
    public void recibirDanio(int cantidad) {
        this.vida -= cantidad;
    }

    /**
     * Funcion que suma una cantidad de vida al jugador.
     *
     * @param cantidad int cantidad a curar
     */
    public void curar(int cantidad) {
        this.vida += cantidad;
    }

    /**
     * Funcion que imprime la cantidad de vida del jugador.
     */
    public void mostrarVida (){
        System.out.println("Vida: " + vida);
    }

    @Override
    public String toString() {
        return nombre + " | Vida: " + vida;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Jugador jugador = (Jugador) o;
        return Objects.equals(nombre, jugador.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nombre);
    }
}
