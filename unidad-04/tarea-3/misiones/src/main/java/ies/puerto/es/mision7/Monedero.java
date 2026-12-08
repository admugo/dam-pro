package ies.puerto.es.mision7;

import java.util.Objects;
import java.util.UUID;

/**
 * Clase Monedero.
 *
 * @author admugo
 * @version 1.0.1
 */
public final class Monedero {
    private final String id;
    private int saldo;

    /**
     * Constructor por defecto con identificador generado.
     */
    public Monedero() {
        this("M-01" + UUID.randomUUID().toString());
    }

    /**
     * Constructor con el identificador del monedero y saldo inicial en cero.
     *
     * @param id String identificador del monedero
     * @throws IllegalArgumentException si el id es nulo o vacio
     */
    public Monedero(String id) {
        this(id, 0);
    }

    /**
     * Constructor completo del monedero.
     *
     * @param id String identificador del monedero
     * @param saldo int saldo inicial no negativo
     * @throws IllegalArgumentException si el id es nulo/vacio o el saldo es negativo
     */
    public Monedero(String id, int saldo) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.id = id.trim();

        if (saldo < 0) {
            throw new IllegalArgumentException();
        }
        this.saldo = saldo;
    }

    /**
     * Funcion que anade una cantidad positiva de monedas al saldo.
     *
     * @param cantidad int cantidad de monedas a anadir
     * @throws IllegalArgumentException si la cantidad no es positiva
     */
    public void anadirMonedas(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException();
        }
        saldo += cantidad;
    }

    /**
     * Funcion que gasta una cantidad positiva de monedas si hay saldo suficiente.
     *
     * @param cantidad int cantidad de monedas a gastar
     * @return boolean true si se realizo el gasto, false si el saldo es insuficiente
     * @throws IllegalArgumentException si la cantidad no es positiva
     */
    public boolean gastar(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException();
        }
        if (cantidad > saldo) {
            return false;
        }
        saldo -= cantidad;
        return true;
    }

    public int getSaldo() {
        return saldo;
    }

    @Override
    public boolean equals(Object otro) {
        if (otro == null || otro.getClass() != getClass()) {
            return false;
        }
        Monedero monedero = (Monedero) otro;
        return Objects.equals(id, monedero.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Monedero{" +
                "id='" + id + '\'' +
                ", saldo=" + saldo +
                '}';
    }
}