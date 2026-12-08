package ies.puerto.es.mision4;

import java.util.Objects;
import java.util.UUID;

/**
 * Clase RobotExplorador.
 *
 * @author admugo
 * @version 1.0.1
 */
public final class RobotExplorador {
    private final String id;
    private int energia;
    private final int energiaMaxima;

    /**
     * Constructor por defecto con identificador generado.
     */
    public RobotExplorador() {
        this("R-01" + UUID.randomUUID().toString());
    }

    /**
     * Constructor con el identificador del robot y energia inicial 10 de 10.
     *
     * @param id String identificador del robot
     * @throws IllegalArgumentException si el id es nulo o vacio
     */
    public RobotExplorador(String id) {
        this(id, 10, 10);
    }

    /**
     * Constructor con identificador y capacidad maxima de energia, iniciando al maximo.
     *
     * @param id String identificador del robot
     * @param energiaMaxima int capacidad maxima de energia
     * @throws IllegalArgumentException si el id es nulo/vacio o la energia maxima no es positiva
     */
    public RobotExplorador(String id, int energiaMaxima) {
        this(id, energiaMaxima, energiaMaxima);
    }

    /**
     * Constructor completo del robot explorador.
     *
     * @param id String identificador del robot
     * @param energia int nivel inicial de energia
     * @param energiaMaxima int capacidad maxima de energia
     * @throws IllegalArgumentException si algun parametro o estado esta fuera de los limites validos
     */
    public RobotExplorador(String id, int energia, int energiaMaxima) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.id = id.trim();

        if (energiaMaxima <= 0) {
            throw new IllegalArgumentException();
        }
        this.energiaMaxima = energiaMaxima;

        if (energia < 0 || energia > energiaMaxima) {
            throw new IllegalArgumentException();
        }
        this.energia = energia;
    }

    /**
     * Funcion que consume una cantidad positiva de energia si hay suficiente disponible.
     *
     * @param cantidad int cantidad de energia a consumir
     * @return boolean true si se consumio la energia, false si no habia suficiente
     * @throws IllegalArgumentException si la cantidad no es positiva
     */
    public boolean consumirEnergia(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException();
        }
        if (cantidad > energia) {
            return false;
        }
        energia -= cantidad;
        return true;
    }

    /**
     * Funcion que recarga una cantidad positiva de energia sin superar el maximo.
     *
     * @param cantidad int cantidad de energia a recargar
     * @throws IllegalArgumentException si la cantidad no es positiva
     */
    public void recargar(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException();
        }
        energia += cantidad;
        if (energia > energiaMaxima) {
            energia = energiaMaxima;
        }
    }

    public int getEnergia() {
        return energia;
    }

    @Override
    public boolean equals(Object otro) {
        if (otro == null || otro.getClass() != getClass()) {
            return false;
        }
        RobotExplorador robot = (RobotExplorador) otro;
        return Objects.equals(id, robot.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "RobotExplorador{" +
                "id='" + id + '\'' +
                ", energia=" + energia +
                ", energiaMaxima=" + energiaMaxima +
                '}';
    }
}