package ies.puerto.es.mision1;

import java.util.Objects;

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
        this("K-01", "Kart básico", 0, 80);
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
     * @throws IllegalArgumentException si el id es nulo o vacio
     */
    public Kart(String id, String nombre, int velocidad, int velocidadMaxima) {
        if (id == null || id.isBlank()){
            throw new IllegalArgumentException();
        }
        this.id = id.trim().toUpperCase();

        if (nombre == null || nombre.isBlank()){
            throw new IllegalArgumentException();
        }
        this.nombre = nombre.trim().toUpperCase();

        if (velocidadMaxima <= 0) {
            throw new IllegalArgumentException();
        }
        this.velocidadMaxima = velocidadMaxima;

        if (velocidad < 0 || velocidad > velocidadMaxima) {
            throw new IllegalArgumentException();
        }
        this.velocidad = velocidad;
    }

    public void acelerar(int incremento) {
        // TODO: Implementar esta operación
        throw new UnsupportedOperationException("Pendiente: Implementar esta operación");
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
        // TODO: Implementar el contrato del objeto
        throw new UnsupportedOperationException("Pendiente: Implementar el contrato del objeto");
    }
}
