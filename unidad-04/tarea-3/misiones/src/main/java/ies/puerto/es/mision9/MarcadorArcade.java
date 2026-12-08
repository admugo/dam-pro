package ies.puerto.es.mision9;

import java.util.Objects;
import java.util.UUID;

/**
 * Clase MarcadorArcade.
 *
 * @author admugo
 * @version 1.0.1
 */
public final class MarcadorArcade {
    private final String id;
    private int puntos;

    /**
     * Constructor por defecto con identificador generado.
     */
    public MarcadorArcade() {
        this("A-01" + UUID.randomUUID().toString());
    }

    /**
     * Constructor con el identificador del marcador y puntuacion inicial en cero.
     *
     * @param id String identificador del marcador
     * @throws IllegalArgumentException si el id es nulo o vacio
     */
    public MarcadorArcade(String id) {
        this(id, 0);
    }

    /**
     * Constructor completo del marcador arcade.
     *
     * @param id String identificador del marcador
     * @param puntos int puntuacion inicial no negativa
     * @throws IllegalArgumentException si el id es nulo/vacio o los puntos son negativos
     */
    public MarcadorArcade(String id, int puntos) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.id = id.trim();

        if (puntos < 0) {
            throw new IllegalArgumentException();
        }
        this.puntos = puntos;
    }

    /**
     * Funcion que calcula el premio segun las gemas recogidas y los segundos restantes.
     *
     * @param gemas int cantidad de gemas no negativa
     * @param segundosRestantes int segundos restantes no negativos
     * @return int puntos obtenidos por el premio
     * @throws IllegalArgumentException si gemas o segundosRestantes son negativos
     */
    public static int calcularPremio(int gemas, int segundosRestantes) {
        if (gemas < 0 || segundosRestantes < 0) {
            throw new IllegalArgumentException();
        }
        return gemas * 10 + segundosRestantes * 2;
    }

    /**
     * Funcion que suma una cantidad positiva de puntos al marcador.
     *
     * @param cantidad int puntos a sumar
     * @throws IllegalArgumentException si la cantidad no es positiva
     */
    public void sumarPuntos(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException();
        }
        puntos += cantidad;
    }

    public int getPuntos() {
        return puntos;
    }

    @Override
    public boolean equals(Object otro) {
        if (otro == null || otro.getClass() != getClass()) {
            return false;
        }
        MarcadorArcade marcador = (MarcadorArcade) otro;
        return Objects.equals(id, marcador.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "MarcadorArcade{" +
                "id='" + id + '\'' +
                ", puntos=" + puntos +
                '}';
    }
}