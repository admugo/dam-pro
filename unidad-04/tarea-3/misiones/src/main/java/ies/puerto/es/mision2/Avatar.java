package ies.puerto.es.mision2;

import java.util.Objects;
import java.util.UUID;

/**
 * Clase Avatar.
 *
 * @author admugo
 * @version 1.0.1
 */
public final class Avatar {
    private final String id;
    private final String nombre;
    private int x;
    private int y;

    /**
     * Constructor por defecto con identificador generado.
     */
    public Avatar() {
        this("A-01" + UUID.randomUUID().toString());
    }

    /**
     * Constructor con el identificador del avatar.
     *
     * @param id String identificador del avatar
     * @throws IllegalArgumentException si el id es nulo o vacio
     */
    public Avatar(String id) {
        this(id, "Avatar", 0, 0);
    }

    /**
     * Constructor completo del avatar.
     *
     * @param id String identificador del avatar
     * @param nombre String nombre del avatar
     * @param x int coordenada horizontal inicial
     * @param y int coordenada vertical inicial
     * @throws IllegalArgumentException si el id o el nombre son nulos o estan en blanco
     */
    public Avatar(String id, String nombre, int x, int y) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.id = id.trim();

        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.nombre = nombre.trim();

        this.x = x;
        this.y = y;
    }

    /**
     * Funcion que desplaza la posicion del avatar en los ejes X e Y.
     *
     * @param desplazamientoX int desplazamiento en el eje X
     * @param desplazamientoY int desplazamiento en el eje Y
     */
    public void mover(int desplazamientoX, int desplazamientoY) {
        x += desplazamientoX;
        y += desplazamientoY;
    }

    /**
     * Funcion que comprueba si este avatar ocupa la misma casilla que otro.
     *
     * @param otro Avatar otro avatar con el que comparar posicion
     * @return boolean true si ambos estan en las mismas coordenadas, false en caso contrario
     */
    public boolean comparteCasillaCon(Avatar otro) {
        if (otro == null) {
            return false;
        }
        return this.x == otro.x && this.y == otro.y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Avatar avatar = (Avatar) o;
        return Objects.equals(id, avatar.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Avatar{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", x=" + x +
                ", y=" + y +
                '}';
    }
}