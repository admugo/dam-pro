package mision02;

import java.util.Objects;

/**
 * Representa una espada del videojuego.
 *
 * @author admugo
 * @version 1.0.1
 */
public class Espada {
    String nombre;
    String material;
    int danio;

    /**
     * Constructor por defecto.
     */
    public Espada() {
    }

    /**
     * Constructor de la clase.
     *
     * @param nombre String nombre de la espada
     * @param material String tipo de material
     * @param danio int cantidad de danio
     * @throws IllegalArgumentException si el nombre o material es nulo o vacio, o el danio negativo
     */
    public Espada(String nombre, String material, int danio) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        this.nombre = nombre.trim();

        if (material == null || material.isBlank()) {
            throw new IllegalArgumentException("El material no puede estar vacío");
        }
        this.material = material.trim();

        if (danio <= 0){
            throw new IllegalArgumentException("El daño debe ser positivo");
        }
        this.danio = danio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public int getDanio() {
        return danio;
    }

    public void setDanio(int danio) {
        this.danio = danio;
    }

    /**
     * Funcion que concatena los tres atributos y lo imprime.
     */
    public void mostrarInformacion() {
        System.out.println(nombre + " - " + material + " - " + danio + " de daño");
    }

    @Override
    public String toString() {
        return nombre + " - " + material + " - " + danio + " de daño";
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        Espada espada = (Espada) object;

        if (!this.nombre.equals(espada.getNombre())) {
            return false;
        }
        return true;
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre);
    }
}
