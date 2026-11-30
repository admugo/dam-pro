package mision05;

import java.util.Objects;

/**
 * Representa el perfil de un jugador del videojuego.
 *
 * @author admugo
 * @version 1.0.1
 */
public class PerfilJugador {
    private String nombre;
    private int nivel;
    private int experiencia;

    /**
     * Constructor por defecto.
     */
    public PerfilJugador() {

    }

    /**
     * Constructor de la clase.
     *
     * @param nombre String nombre del jugador
     * @throws IllegalArgumentException si el texto es nulo o vacio
     */
    public PerfilJugador(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        this.nombre = nombre;
        this.nivel = 1;
        this.experiencia = 0;
    }

    /**
     * Funcion que suma una cantidad de experiencia al jugador.
     *
     * @param cantidad int cantidad de experiencia a sumar
     */
    public void ganarExperiencia(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("XP no válida");
            return;
        }
        experiencia += cantidad;
    }

    /**
     * Funcion que sube de nivel si se tienen al menos 100 de experiencia.
     */
    public void subirNivel() {
        if (experiencia < 100) {
            System.out.println("No se puede subir de nivel");
            return;
        }
        experiencia -= 100;
        nivel++;
        System.out.println("¡Has subido de nivel!");
    }

    /**
     * Funcion que imprime el perfil del jugador.
     */
    public void mostrarPerfil() {
        System.out.println(nombre + " | Nivel: " + nivel + " | XP: " + experiencia);
    }

    @Override
    public String toString() {
        return nombre + " | Nivel: " + nivel + " | XP: " + experiencia;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        PerfilJugador perfil = (PerfilJugador) o;
        return Objects.equals(nombre, perfil.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nombre);
    }
}
