package ies.puerto.es.mision5;

import java.util.Objects;
import java.util.UUID;

/**
 * Clase CronometroCarrera.
 *
 * @author admugo
 * @version 1.0.1
 */
public final class CronometroCarrera {
    private final String id;
    private int vueltas;
    private int mejorTiempo;

    /**
     * Constructor por defecto con identificador generado.
     */
    public CronometroCarrera() {
        this("C-01" + UUID.randomUUID().toString());
    }

    /**
     * Constructor con el identificador del cronometro y estado inicial en cero.
     *
     * @param id String identificador del cronometro
     * @throws IllegalArgumentException si el id es nulo o vacio
     */
    public CronometroCarrera(String id) {
        this(id, 0, 0);
    }

    /**
     * Constructor completo del cronometro de carrera.
     *
     * @param id String identificador del cronometro
     * @param vueltas int numero inicial de vueltas completadas
     * @param mejorTiempo int mejor tiempo registrado en segundos
     * @throws IllegalArgumentException si algun parametro o estado no es valido
     */
    public CronometroCarrera(String id, int vueltas, int mejorTiempo) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.id = id.trim();

        if (vueltas < 0) {
            throw new IllegalArgumentException();
        }
        if (vueltas == 0 && mejorTiempo != 0) {
            throw new IllegalArgumentException();
        }
        if (vueltas > 0 && mejorTiempo <= 0) {
            throw new IllegalArgumentException();
        }

        this.vueltas = vueltas;
        this.mejorTiempo = mejorTiempo;
    }

    /**
     * Funcion que registra una nueva vuelta y actualiza el mejor tiempo si corresponde.
     *
     * @param segundos int duracion de la vuelta en segundos
     * @throws IllegalArgumentException si los segundos no son positivos
     */
    public void registrarVuelta(int segundos) {
        if (segundos <= 0) {
            throw new IllegalArgumentException();
        }
        vueltas++;
        if (mejorTiempo == 0 || segundos < mejorTiempo) {
            mejorTiempo = segundos;
        }
    }

    public int getVueltas() {
        return vueltas;
    }

    public int getMejorTiempo() {
        return mejorTiempo;
    }

    @Override
    public boolean equals(Object otro) {
        if (otro == null || otro.getClass() != getClass()) {
            return false;
        }
        CronometroCarrera cronometro = (CronometroCarrera) otro;
        return Objects.equals(id, cronometro.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "CronometroCarrera{" +
                "id='" + id + '\'' +
                ", vueltas=" + vueltas +
                ", mejorTiempo=" + mejorTiempo +
                '}';
    }
}