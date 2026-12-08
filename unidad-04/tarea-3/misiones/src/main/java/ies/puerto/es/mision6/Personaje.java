package ies.puerto.es.mision6;

import java.util.Objects;
import java.util.UUID;

/**
 * Clase Personaje.
 *
 * @author admugo
 * @version 1.0.1
 */
public final class Personaje {
    private final String id;
    private final String nombre;
    private int vida;
    private final int vidaMaxima;

    /**
     * Constructor por defecto con identificador generado.
     */
    public Personaje() {
        this("P-01" + UUID.randomUUID().toString());
    }

    /**
     * Constructor con el identificador del personaje y valores iniciales por defecto.
     *
     * @param id String identificador del personaje
     * @throws IllegalArgumentException si el id es nulo o vacio
     */
    public Personaje(String id) {
        this(id, "Personaje", 100, 100);
    }

    /**
     * Constructor con identificador, nombre y vida maxima, iniciando con la vida al maximo.
     *
     * @param id String identificador del personaje
     * @param nombre String nombre del personaje
     * @param vidaMaxima int vida maxima del personaje
     * @throws IllegalArgumentException si el id o nombre son nulos/vacio o la vida maxima no es positiva
     */
    public Personaje(String id, String nombre, int vidaMaxima) {
        this(id, nombre, vidaMaxima, vidaMaxima);
    }

    /**
     * Constructor completo del personaje.
     *
     * @param id String identificador del personaje
     * @param nombre String nombre del personaje
     * @param vida int vida inicial del personaje
     * @param vidaMaxima int vida maxima del personaje
     * @throws IllegalArgumentException si algun parametro o estado esta fuera de los limites validos
     */
    public Personaje(String id, String nombre, int vida, int vidaMaxima) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.id = id.trim();

        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.nombre = nombre.trim();

        if (vidaMaxima <= 0) {
            throw new IllegalArgumentException();
        }
        this.vidaMaxima = vidaMaxima;

        if (vida < 0 || vida > vidaMaxima) {
            throw new IllegalArgumentException();
        }
        this.vida = vida;
    }

    /**
     * Funcion que aplica una cantidad positiva de danio sin bajar de cero de vida.
     *
     * @param puntos int puntos de danio a recibir
     * @throws IllegalArgumentException si los puntos no son positivos
     */
    public void recibirDanio(int puntos) {
        if (puntos <= 0) {
            throw new IllegalArgumentException();
        }
        vida -= puntos;
        if (vida < 0) {
            vida = 0;
        }
    }

    /**
     * Funcion que cura una cantidad positiva de vida si el personaje no esta a cero.
     *
     * @param puntos int puntos de vida a recuperar
     * @return boolean true si se aplico la curacion, false si la vida estaba a cero
     * @throws IllegalArgumentException si los puntos no son positivos
     */
    public boolean curar(int puntos) {
        if (puntos <= 0) {
            throw new IllegalArgumentException();
        }
        if (vida == 0) {
            return false;
        }
        vida += puntos;
        if (vida > vidaMaxima) {
            vida = vidaMaxima;
        }
        return true;
    }

    public int getVida() {
        return vida;
    }

    /**
     * Funcion que indica si el personaje sigue activo con vida mayor que cero.
     *
     * @return boolean true si vida es mayor que cero, false en caso contrario
     */
    public boolean estaActivo() {
        return vida > 0;
    }

    @Override
    public boolean equals(Object otro) {
        if (otro == null || otro.getClass() != getClass()) {
            return false;
        }
        Personaje personaje = (Personaje) otro;
        return Objects.equals(id, personaje.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Personaje{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", vida=" + vida +
                ", vidaMaxima=" + vidaMaxima +
                '}';
    }
}