package ies.puerto.es.mision1;

import java.util.Objects;
import java.util.UUID;

/**
 * Clase Kart.
 *
 * @author admugo
 * @version 1.0.1
 */
public final class Kart {
    private final String id;
    private final String nombre;
    private int velocidad;
    private final int velocidadMaxima;

    /**
     * Constructor por defecto.
     */
    public Kart() {
        this("K-01"+ UUID.randomUUID().toString(), "Kart básico", 0, 80);
    }

    /**
     * Constructor con el identificador del kart.
     * @param id String identificador unico del kart
     * @throws IllegalArgumentException si el id es nulo o vacio
     */
    public Kart(String id) {
        this(id, "Kart básico", 0, 80);
    }

    /**
     * Constructor con todos las propiedades menos la velocidad.
     *
     * @param id String identificador del kart
     * @param nombre String nombre del kart
     * @param velocidadMaxima int velocidad maxima del kart
     * @throws IllegalArgumentException si el id es nulo o vacio
     */
    public Kart(String id, String nombre, int velocidadMaxima) {
        this(id, nombre, 0, velocidadMaxima);
    }

    /**
     * Constructor con todas las propiedades.
     *
     * @param id String identificador del kart
     * @param nombre String nombre del kart
     * @param velocidad int velocidad del kart
     * @param velocidadMaxima int velocidad maxima del kart
     * @throws IllegalArgumentException si el id o nombre es nulo o vacio, la velocidad maxima igual o menor a cero o
     * si la velocidad es mayor quee la maxima o menor que cero
     */
    public Kart(String id, String nombre, int velocidad, int velocidadMaxima) {
        if (id == null || id.isBlank()){
            throw new IllegalArgumentException();
        }
        this.id = id.trim();

        if (nombre == null || nombre.isBlank()){
            throw new IllegalArgumentException();
        }
        this.nombre = nombre.trim();

        if (velocidadMaxima <= 0) {
            throw new IllegalArgumentException();
        }
        this.velocidadMaxima = velocidadMaxima;

        if (velocidad < 0 || velocidad > velocidadMaxima) {
            throw new IllegalArgumentException();
        }
        this.velocidad = velocidad;
    }

    /**
     * Funcion que incrementa la velocidad del kart sin superar la maxima.
     *
     * @param incremento int cantidad a sumar a la velocidad
     * @throws IllegalArgumentException si el incremento no es positivo
     */
    public void acelerar(int incremento) {
        if (incremento <= 0) {
            throw new IllegalArgumentException();
        }
        velocidad += incremento;
        if (velocidad > velocidadMaxima) {
            velocidad = velocidadMaxima;
        }
    }

    public int getVelocidad() {
        return velocidad;
    }

    @Override
    public boolean equals(Object otro) {
        if (otro == null || otro.getClass() != getClass()) {
            return false;
        }
        Kart kart = (Kart) otro;
        if (!id.equals(kart.id)) {
            return false;
        }
        return true;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Kart{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", velocidad=" + velocidad +
                ", velocidadMaxima=" + velocidadMaxima +
                '}';
    }
}
